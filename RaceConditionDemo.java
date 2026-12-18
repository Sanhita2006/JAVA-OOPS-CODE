class SharedPrinter {
    public void printDocument(String docName) {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + " printing " + docName + " - page " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

class PrintTask implements Runnable {
    private SharedPrinter printer;
    private String docName;

    public PrintTask(SharedPrinter printer, String docName) {
        this.printer = printer;
        this.docName = docName;
    }

    @Override
    public void run() {
        printer.printDocument(docName);
    }
}

public class RaceConditionDemo {
    public static void main(String[] args) {
        SharedPrinter printer = new SharedPrinter();

        Thread t1 = new Thread(new PrintTask(printer, "Report.pdf"), "Thread-1");
        Thread t2 = new Thread(new PrintTask(printer, "Invoice.pdf"), "Thread-2");

        t1.start();
        t2.start();
    }
}