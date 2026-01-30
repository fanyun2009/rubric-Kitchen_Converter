# Use Java development environment
FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /workspace

# Install common development tools
RUN apt-get update && \
    apt-get install -y \
    vim \
    nano \
    less \
    curl \
    git \
    && rm -rf /var/lib/apt/lists/*

# Copy project files
COPY . /workspace/

# Default to bash shell
CMD ["/bin/bash"]