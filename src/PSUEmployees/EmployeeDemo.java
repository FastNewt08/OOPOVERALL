package PSUEmployees;

public class EmployeeDemo {
    public static void main(String[] args) {
        PSUEmployee employee = new PSUEmployee("0101", "Ezra", "ezra1@psu.employee");
        Faculty faculty = new Faculty("0102", "Kath", "kathdg@psu.faculty", "Instructor II");
        Staff staff = new Staff("0104", "Rel", "rel@psu.staff", "Admin Office");
        TeachingAssistant tA = new TeachingAssistant("0103", "Wilfredo", "wc@psu.tA", "Teaching Ass. I");


        employee.displayInfo();
        System.out.println();

        faculty.setDepartment("College Of Computing");
        faculty.displayInfo();
        System.out.println();

        staff.setRole("Cashier");
        staff.displayInfo();
        System.out.println();

        tA.setSubject("MMW");
        tA.displayInfo();
    }

}

