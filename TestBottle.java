class Bottle {
    private double capacity;
    private double currentVolume;

    public Bottle(double capacity) {
        this.capacity = capacity;
        this.currentVolume = 0;
    }

    public void fill(double amount) {
        if (currentVolume + amount > capacity) {
            currentVolume = capacity;
            System.out.println("Bottle is now full (" + capacity + " ml).");
        } else {
            currentVolume += amount;
            System.out.println("Filled " + amount + " ml. Current volume: " + currentVolume + " ml.");
        }
    }

    public void drink(double amount) {
        if (amount > currentVolume) {
            System.out.println("Not enough water! Drank remaining " + currentVolume + " ml.");
            currentVolume = 0;
        } else {
            currentVolume -= amount;
            System.out.println("Drank " + amount + " ml. Remaining: " + currentVolume + " ml.");
        }
    }

    public void display() {
        System.out.println("Bottle Capacity: " + capacity + " ml | Current: " + currentVolume + " ml");
    }
}

public class TestBottle {
    public static void main(String[] args) {
        Bottle b = new Bottle(1000);
        b.display();
        b.fill(600);
        b.drink(250);
        b.display();
    }
}