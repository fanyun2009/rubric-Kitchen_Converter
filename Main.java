// Main.java
import java.io.*;
import java.util.*;
import java.util.regex.*;

public class Main {
    static class Unit {
        String name, abbr, baseUnit, type;
        double base;

        Unit(String n, String a, double b, String bu, String t) {
            name = n;
            abbr = a;
            base = b;
            baseUnit = bu;
            type = t;
        }
    }

    static Map<String, Unit> units = new HashMap<>();
    static double currentBase;
    static String currentType;
    static String currentLoaded;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        // load units
        loadUnits("src/units.csv");

        boolean running = true;
        while (running) {
            System.out.print("> ");
            String line = scanner.nextLine().trim();
            if (line.equals("exit")) {
                running = false;
                continue;
            }

            Pattern loadPattern = Pattern.compile("^(\\d+\\.?\\d*)\\s+(\\w+)$");
            Matcher m = loadPattern.matcher(line);
            if (m.matches()) {
                double amount = Double.parseDouble(m.group(1));
                String unitAbbr = m.group(2);
                Unit u = units.get(unitAbbr);
                if (u == null) {
                    System.out.println(". Unknown unit: " + unitAbbr);
                    continue;
                }
                currentBase = amount * u.base;
                currentType = u.type;
                currentLoaded = amount + " " + unitAbbr;
                System.out.println(". Loaded " + currentLoaded);
            } else if (line.startsWith("to ")) {
                String toAbbr = line.substring(3).trim();
                Unit toU = units.get(toAbbr);
                if (toU == null) {
                    System.out.println(". Unknown unit: " + toAbbr);
                    continue;
                }
                if (!toU.type.equals(currentType)) {
                    System.out.println(". Cannot convert between different types");
                    continue;
                }
                double converted = currentBase / toU.base;
                System.out.println(". " + currentLoaded + " = " + String.format("%.4f", converted) + " " + toAbbr);
            } else {
                System.out.println(". Unknown command");
            }
        }
    }

    private static void loadUnits(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine(); // header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                Unit u = new Unit(parts[0], parts[1], Double.parseDouble(parts[2]), parts[3], parts[4]);
                units.put(parts[1], u);
            }
        }
    }
}