public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }


    public double subtract(double a, double b) {
        return a - b;
    }


    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero.");
        }
        return a / b;
    }


    public double modulo(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot modulo by zero.");
        }
        return a % b;
    }

    public double absolute(double a) {
        return Math.abs(a);
    }


    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public double squareRoot(double a) {
        if (a < 0) {
            throw new IllegalArgumentException("Cannot calculate square root of negative number.");
        }
        return Math.sqrt(a);
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("=== Calculator Demo ===");
        System.out.println("10 + 5  = " + calc.add(10, 5));
        System.out.println("10 - 5  = " + calc.subtract(10, 5));
        System.out.println("10 * 5  = " + calc.multiply(10, 5));
        System.out.println("10 / 5  = " + calc.divide(10, 5));
        System.out.println("10 % 3  = " + calc.modulo(10, 3));
        System.out.println("|-7|    = " + calc.absolute(-7));
        System.out.println("2 ^ 8   = " + calc.power(2, 8));
        System.out.println("sqrt(25)     = " + calc.squareRoot(25));
    }
}
