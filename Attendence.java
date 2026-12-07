
abstract class Attendance {
    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Working Hours: " + calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {
    double inTime, outTime;

    OfficeAttendance(double in, double out) {
        inTime = in;
        outTime = out;
    }

    double calculateWorkingHours() {
        return outTime - inTime;
    }
}

class RemoteAttendance extends Attendance {
    double login, logout, breakTime;

    RemoteAttendance(double in, double out, double breakTime) {
        login = in;
        logout = out;
        this.breakTime = breakTime;
    }

    double calculateWorkingHours() {
        return logout - login - breakTime;
    }
}

class Main {
    public static void main(String[] args) {
        OfficeAttendance o = new OfficeAttendance(9, 18);
        RemoteAttendance r = new RemoteAttendance(9, 19, 1);

        System.out.println("Office Attendance");
        o.displayAttendance();

        System.out.println("Remote Attendance");
        r.displayAttendance();
    }
}
