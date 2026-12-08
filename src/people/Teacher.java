package people;


public class Teacher extends Member {
    private static final int MAX_ITEMS = 5;
    private final String department;


    public Teacher(int membershipId, String name, String department) {
        super(membershipId, name, "Teacher", MAX_ITEMS);
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department must not be blank.");
        }
        this.department = department.trim();
    }

    public String getDepartment() { return department; }

    @Override
    public String getExtraDetail() {
        return "Department: " + department;
    }
}