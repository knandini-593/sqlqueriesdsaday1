
import java.util.ArrayList;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Project {
    String projectName, duration, status;

    Project(String name, String duration) {
        projectName = name;
        this.duration = duration;
        status = "Active";
    }
}

class Team extends Project {
    ArrayList<Employee> members = new ArrayList<>();

    Team(String name, String duration) {
        super(name, duration);
    }

    void addEmployee(Employee e) {
        for (Employee m : members) {
            if (m.id == e.id) {
                System.out.println("Employee already allocated");
                return;
            }
        }
        members.add(e);
        System.out.println(e.name + " allocated successfully");
    }

    void display() {
        System.out.println("Project: " + projectName);
        System.out.println("Duration: " + duration);
        System.out.println("Status: " + status);

        for (Employee e : members) {
            System.out.println(e.id + " " + e.name);
        }
    }
}

class ProjectManager extends Employee {
    ProjectManager(int id, String name) {
        super(id, name);
    }
}

class Main {
    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager(1, "Ravi");
        Team t = new Team("Student Management", "3 Months");

        Employee e1 = new Employee(101, "Nandini");
        Employee e2 = new Employee(102, "Priya");

        t.addEmployee(e1);
        t.addEmployee(e2);
        t.addEmployee(e1);

        System.out.println("Project Manager: " + pm.name);
        t.display();
    }
}
