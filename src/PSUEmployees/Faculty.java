package PSUEmployees;

public class Faculty extends PSUEmployee {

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
        System.out.println("Faculty: ");
        System.out.println("ID: " + super.getId());
        System.out.println("Name: " + super.getName());
        System.out.println("Email: " + super.getEmail());
        System.out.println("Department: " + this.department);
        System.out.println("Rank: " + this.rank);
    }
    
}
