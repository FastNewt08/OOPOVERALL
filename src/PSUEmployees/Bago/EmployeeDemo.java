package PSUEmployees.Bago;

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
        System.out.println("Employee Id: " + this.id);
        System.out.println("Employee Name: " + this.name);
        System.out.println("Employee Email: " + this.email);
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
class Faculty extends PSUEmployee{

    private String department;
    private String rank;

    public Faculty(String id, String name, String email, String rank) {
        super(id, name, email);
        this.rank = rank;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public String getDepartment() {
        return department;
    }

    public String getRank() {
        return rank;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Employee Department: " + this.department);
        System.out.println("Employee Rank: " + this.rank);
    }
}
class Staff extends PSUEmployee{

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
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Employee Office: " + this.office);
        System.out.println("Employee Role: " + this.role);
    }
}
class TeachingAssistant extends Faculty{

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
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Employee Subject: " + this.subject);
        System.out.println("Employee idNumber: " + super.getRank());
    }
}
public class EmployeeDemo {
    public static void main(String[] args) {
        PSUEmployees.Bago.PSUEmployee employee = new PSUEmployees.Bago.PSUEmployee("0101", "Ezra", "ezra1@psu.employee");
        PSUEmployees.Bago.Faculty faculty = new PSUEmployees.Bago.Faculty("0102", "Kath", "kathdg@psu.faculty", "Instructor II");
        PSUEmployees.Bago.Staff staff = new PSUEmployees.Bago.Staff("0104", "Rel", "rel@psu.staff", "Admin Office");
        PSUEmployees.Bago.TeachingAssistant tA = new PSUEmployees.Bago.TeachingAssistant("0103", "Wilfredo", "wc@psu.tA", "Teaching Ass. I");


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
