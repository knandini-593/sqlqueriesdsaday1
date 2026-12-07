
abstract class Insurance {
    String name;

    Insurance(String name) {
        this.name = name;
    }

    abstract double calculatePremium();

    void display() {
        System.out.println(name + " Premium: " + calculatePremium());
    }
}

class CarInsurance extends Insurance {
    CarInsurance(String name) {
        super(name);
    }

    double calculatePremium() {
        return 8000;
    }
}

class BikeInsurance extends Insurance {
    BikeInsurance(String name) {
        super(name);
    }

    double calculatePremium() {
        return 3000;
    }
}

class HealthInsurance extends Insurance {
    HealthInsurance(String name) {
        super(name);
    }

    double calculatePremium() {
        return 5000;
    }
}

class Main {
    public static void main(String[] args) {
        Insurance i;

        i = new CarInsurance("Car Insurance");
        i.display();

        i = new BikeInsurance("Bike Insurance");
        i.display();

        i = new HealthInsurance("Health Insurance");
        i.display();
    }
}
