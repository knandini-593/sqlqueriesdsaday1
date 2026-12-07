
class Employee {
    int id;
    String name, department;

    Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println(id + " " + name + " " + department);
    }
}

class TeachingStaff extends Employee {
    String subject;
    int hours;

    TeachingStaff(int id, String name, String dept, String subject, int hours) {
        super(id, name, dept);
        this.subject = subject;
        this.hours = hours;
    }

    void salary() {
        System.out.println("Teaching Salary: " + (hours * 500));
    }

    void display() {
        super.display();
        System.out.println(subject + " " + hours);
        salary();
    }
}

class NonTeachingStaff extends Employee {
    String role;
    int hours;

    NonTeachingStaff(int id, String name, String dept, String role, int hours) {
        super(id, name, dept);
        this.role = role;
        this.hours = hours;
    }

    void salary() {
        System.out.println("Non Teaching Salary: " + (hours * 200));
    }

    void display() {
        super.display();
        System.out.println(role + " " + hours);
        salary();
    }
}

class Main {
    public static void main(String[] args) {
        TeachingStaff t = new TeachingStaff(1, "Ravi", "CSE", "Java", 20);
        NonTeachingStaff n = new NonTeachingStaff(2, "Raju", "Office", "Clerk", 30);

        t.display();
        n.display();
    }
}
