# british-spoken-time-java
Java program that takes a time in HH:mm format and outputs the British spoken form (like quarter past four, noon, midnight)

# build jar
```shell
cd cd british-spoken-time-v1/
mvn clean package
```

# Run jar
```shell
cd cd british-spoken-time-v1/
java -jar target/british-spoken-time-v1-1.0-SNAPSHOT.jar
```

# Run jar with inputs
```shell
cd cd british-spoken-time-v1/
java -jar target/british-spoken-time-v1-1.0-SNAPSHOT.jar 01:00 14:15 22:32
```

# Run test cases
```shell
cd cd british-spoken-time-v1/
mvn test
```