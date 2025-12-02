package PSUEmployees;
public class PSUEmployee {
    private String id;
    private String name;
    private String email;

    public PSUEmployee(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    public void displayInfo(){
        System.out.println("Employee:");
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
