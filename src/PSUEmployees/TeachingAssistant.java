package PSUEmployees;
public class TeachingAssistant extends Faculty{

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
        System.out.println("Teaching Assistant: ");
        System.out.println("ID: " + super.getId());
        System.out.println("Name: " + super.getName());
        System.out.println("Email: " + super.getEmail());
        System.out.println("Rank: " + super.getRank());
        System.out.println("Subject: " + this.subject);
        System.out.println("ID Number: " + super.getId());
    }
}
