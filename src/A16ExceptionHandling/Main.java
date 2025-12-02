package A16ExceptionHandling;

class EmailValidator{

    public void validate (String email){
        if (email == null || email.isEmpty()){
            throw new IllegalArgumentException("Email address cannot be empty.");
        }
        if (!email.contains("@")){
            throw new IllegalArgumentException("Email is missing the '@' symbol.");
        }
        if (email.contains(" ")){
            throw new IllegalArgumentException("Email cannot contain spaces.");
        }
        int atIndex = email.indexOf('@');
        String afterAt = email.substring(atIndex + 1);

        if (!afterAt.contains(".")) {
            throw new IllegalArgumentException("Invalid domain format. Missing a dot after '@'.");
        }
    }
}
public class Main {
    public static void main(String[] args) {

        EmailValidator validator = new EmailValidator();



        // Test cases: Mix of valid and invalid inputs

        String[] emailTests = {

                "student@university.edu",
                null,
                "",
                "missingatSymbol.com",
                "john.doe @gmail.com",
                "user@domaincom",
                "support@startup.io"
        };

        System.out.println("--- Starting Email Validation Tests ---");
        System.out.println();

        for (String email : emailTests) {
            try {
                validator.validate(email);
                System.out.println("VALID: " + email);
            } catch (IllegalArgumentException e) {
                System.out.println("INVALID: " + email);
                System.out.println("Reason: " + e.getMessage());
            }
            System.out.println("------------------------------------------------");
        }
    }
}
