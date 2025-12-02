package TeacherLABQuiz;

class Teacher {
    private String teacherID;
    private Fullname name;
    private Specialization specialization;

    public Teacher(String teacherID, Fullname name, Specialization specialization){
        this.teacherID = teacherID;
        this.name = name;
        this.specialization = specialization;
    }

    public String getTeacherID() {
        return teacherID;
    }

    public Fullname getName() {
        return name;
    }

    public Specialization getSpecialization() {
        return specialization;
    }
    static class Fullname{
        private String firstName;
        private String middleName;
        private String lastName;

        public Fullname(String firstName, String middleName, String lastName) {
            this.firstName = firstName;
            this.middleName = middleName;
            this.lastName = lastName;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getMiddleName() {
            return middleName;
        }

        public void setMiddleName(String middleName) {
            this.middleName = middleName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }
    }
    static class Specialization{
        private String subject;
        private int level;

        public Specialization(String subject, int level) {
            this.subject = subject;
            this.level = level;
        }

        public String getSubject() {
            return subject;
        }

        public void setSubject(String subject) {
            this.subject = subject;
        }

        public int getLevel() {
            return level;
        }

        public void setLevel(int level) {
            this.level = level;
        }
    }
}
public class TeacherDemoClass {
    public static void main(String[] args) {
        Teacher.Fullname fullname = new Teacher.Fullname("Kim ", "Arel ", "Lumandas ");
        Teacher.Specialization specialization = new Teacher.Specialization("Comp Org", 3);
        Teacher teacher = new Teacher("02121", fullname, specialization);

        teacher.getName().setFirstName("Arni");
        teacher.getName().setMiddleName("Felix");
        teacher.getName().setLastName("Tamayo");

        teacher.getSpecialization().setSubject("OOP");
        teacher.getSpecialization().setLevel(5);

        System.out.println("Teacher ID: " + teacher.getTeacherID());
        System.out.println("Teacher's FN: " + teacher.getName().getFirstName());
        System.out.println("Teacher's MN: " + teacher.getName().getMiddleName());
        System.out.println("Teacher's LN: " + teacher.getName().getLastName());

        System.out.println("Teacher's Subject: " + teacher.getSpecialization().getSubject());


    }
}
