# Calculator Project

A simple Java calculator that supports basic arithmetic operations.

## Project Structure

```
calculator-project/
├── src/
│   └── Calculator.java       # Main program logic
├── test/
│   └── CalculatorTest.java   # Unit tests (JUnit 5)
└── README.md
```

## Features

| Method        | Description                        |
|---------------|------------------------------------|
| `add`         | Adds two numbers                   |
| `subtract`    | Subtracts two numbers              |
| `multiply`    | Multiplies two numbers             |
| `divide`      | Divides two numbers (throws error if divisor is 0) |
| `modulo`      | Returns the remainder of division  |
| `absolute`    | Returns the absolute value         |
| `power`       | Raises a number to a given power   |
| `squareRoot`  | Returns the square root of a number|



## How to Compile and Run

### Compile
```bash
javac src/Calculator.java
```

### Run
```bash
java -cp src Calculator
```

### Run Tests (requires JUnit 5)
```bash
javac -cp .:junit-platform-console-standalone.jar src/Calculator.java test/CalculatorTest.java
java -jar junit-platform-console-standalone.jar --class-path . --scan-class-path
```

## Requirements
- Java 8 or higher
- JUnit 5 (for running tests)

