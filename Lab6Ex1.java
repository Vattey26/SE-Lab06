class Subject {

    public static final int MAX_CREDIT_HOURS = 4;
    public static final int MIN_CREDIT_HOURS = 1;

    private static final String PROGRAM_NAME = "Year 2 International Program";

    private String subjectName;
    private int creditHours;

    public Subject(String subjectName, int creditHours) {
        setName(subjectName);
        this.creditHours = creditHours;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public static String getProgramName() {
        return PROGRAM_NAME;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Subject name cannot be null or empty.");
        }
        this.subjectName = name;
    }

    public void printInfo() {
        ;
        System.out.println("Name   : " + subjectName);
        System.out.println("Credit : " + creditHours);
        System.out.println("Program: " + PROGRAM_NAME);
    }
}

class Lab6Ex1 {
    public static void main(String[] args) {

        Subject se = new Subject("Software Engineering", 3);

        System.out.println("Program: " + Subject.getProgramName());
        System.out.println("Subject Name: " + se.getSubjectName());
        System.out.println("Credit Hours: " + se.getCreditHours());

        System.out.println();

        se.printInfo();

        System.out.println();

        try {
            se.setName("");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
