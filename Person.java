
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Doctor extends Person {
    String specialization;

    Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }
}

class Patient extends Person {
    int patientId;

    Patient(String name, int age, int id) {
        super(name, age);
        patientId = id;
    }
}

class Appointment {
    Doctor d;
    Patient p;
    String date;
    double fee;
    static String bookedDate = "";

    Appointment(Doctor d, Patient p, String date, double fee) {
        this.d = d;
        this.p = p;
        this.date = date;
        this.fee = fee;
    }

    void book() {
        String slot = d.name + date;
        if (slot.equals(bookedDate)) {
            System.out.println("Slot not available");
        } else {
            bookedDate = slot;
            System.out.println("Appointment Booked");
            System.out.println("Doctor: " + d.name);
            System.out.println("Patient: " + p.name);
            System.out.println("Date: " + date);
            System.out.println("Fee: " + fee);
        }
    }
}

class Main {
    public static void main(String[] args) {
        Doctor d = new Doctor("Ravi", 40, "Cardiology");
        Patient p = new Patient("Nandini", 20, 101);

        Appointment a = new Appointment(d, p, "10-12-2026", 500);
        a.book();

        Appointment a2 = new Appointment(d, new Patient("Priya", 21, 102),
                                         "10-12-2026", 500);
        a2.book();
    }
}
