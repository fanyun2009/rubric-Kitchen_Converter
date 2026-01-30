Kitchen Converter

# Overview

- This is a command-line-based kitchen unit converter written in Java. 

It allows users to convert various kitchen measurements from one unit to another. Units are loaded from a database file, "units.csv", and users can convert between units of the same type (e.g., weight, volume).

# Requirements 

- Java 8 or higher

- A CSV file (units.csv) containing units data.


# Usage

- Type in units to load them
- Convert to other units with the "to" command

> 1 kg
. Loaded 1.0 kg
> to lb
. 1.0 kg = 2.2046 lb
> exit


# Database format

The units are loaded from a CSV file (default file path: src/units.csv

Sample of structure:
	
Name		Unit	BaseValue	BaseUnit	Type
---------------------------------------------------------------
Cup		cup	236.588		ml		volume
Kilogram	kg	1000		g		mass



