# Stage 1: Compile the code
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY LoginApp.java .
RUN javac LoginApp.java

# Stage 2: Run the code
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/LoginApp.class .
CMD ["java", "LoginApp"]
