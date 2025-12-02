package PSUEmployees;
public class Staff extends PSUEmployee{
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
        System.out.println("Staff: ");
        System.out.println("ID: " + super.getId());
        System.out.println("Name: " + super.getName());
        System.out.println("Email: " + super.getEmail());
        System.out.println("Office: " + this.office);
        System.out.println("Role: " + this.role);
    }
}
