public class Calculator {
    int i1 = 0;
    int i2 = 0;

    // Constructor
    public Calculator(int a, int b) {
        this.i1 = a;
        this.i2 = b;
    }

    public int add() {
        return i1 + i2;
    }
}

class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator(10, 20);
        int result = calc.add();
        System.out.println(result);
    }
}