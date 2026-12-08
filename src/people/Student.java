package people;


public class Student extends Member {
    private static final int MAX_ITEMS = 3;
    private final int grade;


    public Student(int membershipId, String name, int grade) {
        super(membershipId, name, "Student", MAX_ITEMS);
        if (grade < 1 || grade > 12) {
            throw new IllegalArgumentException("Grade must be between 1 and 12.");
        }
        this.grade = grade;
    }

    public int getGrade() { return grade; }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}