# Use a base image with Java and Maven
FROM maven:3.6.3-jdk-11

# Set the working directory in the container
WORKDIR /app

# Copy the project files into the container
COPY . .

# Make testRun.sh executable
RUN chmod +x ./testRun.sh

# Run tests when the container starts (optional)
CMD ["sh", "./testRun.sh"]
