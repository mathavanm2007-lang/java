package Day12;

class Calculator {
    void calculate(int a, int b) {
        System.out.println("Calculation");
    }
}


class Addition extends Calculator {
    @Override
    void calculate(int a, int b) {
        System.out.println("Addition: " + (a + b));
    }
}

class Subtraction extends Calculator {
    @Override
    void calculate(int a, int b) {
        System.out.println("Subtraction: " + (a - b));
    }
}

class Multiplication extends Calculator {
    @Override
    void calculate(int a, int b) {
        System.out.println("Multiplication: " + (a * b));
    }
}

class Division extends Calculator {
    @Override
    void calculate(int a, int b) {
        System.out.println("Division: " + (a / b));
    }
}

public class Main {
    public static void main(String[] args) {

        Calculator c;

        c = new Addition();
        c.calculate(20, 10);

        c = new Subtraction();
        c.calculate(20, 10);

        c = new Multiplication();
        c.calculate(20, 10);

        c = new Division();
        c.calculate(20, 10);
    }
}
