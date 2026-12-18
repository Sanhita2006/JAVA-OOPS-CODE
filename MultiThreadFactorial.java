class FactorialThread extends Thread {
    private int number;

    public FactorialThread(int number) {
        this.number = number;
    }

    @Override
    public void run() {
        long fact = 1;
        for (int i = 1; i <= number; i++) {
            fact *= i;
        }
        System.out.println("Factorial of " + number + " = " + fact);
    }
}

public class MultiThreadFactorial {
    public static void main(String[] args) {
        FactorialThread t1 = new FactorialThread(5);
        FactorialThread t2 = new FactorialThread(7);
        FactorialThread t3 = new FactorialThread(10);

        t1.start();
        t2.start();
        t3.start();
    }
}