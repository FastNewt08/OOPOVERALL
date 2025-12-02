package Lab;
class PSUEmployee {
    private String id;
    private String name;
    private String email;

    public PSUEmployee(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    public void displayInfo(){

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final String getEmail() {
        return email;
    }
}
class Faculty extends PSUEmployee {

    private String department;
    private String rank;


    public Faculty(String id, String name, String email, String rank) {
        super(id, name, email);
        this.rank = rank;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }
    @Override
    public void displayInfo(){

        super.displayInfo();
        System.out.println("Department: " + this.department);
        System.out.println("Rank: " + this.rank);
    }

}
class Staff extends PSUEmployee {
    private String office;
    private String role;

    public Staff(String id, String name, String email, String office) {
        super(id, name, email);
        this.office = office;
    }

    public String getOffice() {
        return office;
    }

    public void setOffice(String office) {
        this.office = office;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public void displayInfo(){

        super.displayInfo();
        System.out.println("Office: " + this.office);
        System.out.println("Role: " + this.role);
    }
}
class TeachingAssistant extends Faculty {

    private String subject;
    private String idNumber;


    public TeachingAssistant(String id, String name, String email, String rank) {
        super(id, name, email, rank);
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    @Override
    public void displayInfo(){

       super.displayInfo();
        System.out.println("Subject: " + this.subject);
        System.out.println("ID Number: " + super.getId());
    }
}


public class EmployeeDemo {
    static void main() {
        PSUEmployee employee = new PSUEmployee("0101", "Ezra", "ezra1@psu.employee");
        Faculty faculty = new Faculty("0102", "Kath", "kathdg@psu.faculty", "Instructor II");
        Staff staff = new Staff("0104", "Rel", "rel@psu.staff", "Admin Office");
        TeachingAssistant tA = new TeachingAssistant("0103", "Wilfredo", "wc@psu.tA", "Teaching Ass. I");

        System.out.println("Employee:");
        employee.displayInfo();
        System.out.println();

        System.out.println("Faculty: ");
        faculty.setDepartment("College Of Computing");
        faculty.displayInfo();
        System.out.println();

        System.out.println("Staff: ");
        staff.setRole("Cashier");
        staff.displayInfo();
        System.out.println();

        System.out.println("Teaching Assistant: ");
        tA.setDepartment("College of Arts and Education");
        tA.setSubject("MMW");
        tA.displayInfo();
    }

}

//Employee:
//ID: 0101
//Name: Ezra
//Email: ezra1@psu.employee
//
//Faculty:
//ID: 0102
//Name: Kath
//Email: kathdg@psu.faculty
//Department: College Of Computing
//Rank: Instructor II
//
//Staff:
//ID: 0104
//Name: Rel
//Email: rel@psu.staff
//Office: Admin Office
//Role: Cashier
//
//Teaching Assistant:
//ID: 0103
//Name: Wilfredo
//Email: wc@psu.tA
//Rank: Teaching Ass. I
//Subject: MMW
//ID Number: 0103
