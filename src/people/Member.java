package people;

// Parent class for Student & Teacher who can borrow items

public class Member {
    private final int membershipId;
    private final String name;
    private final String typeName;
    private final int borrowLimit;
    private int borrowedCount;

    protected Member(int membershipId, String name, String typeName, int borrowLimit) {
        if (membershipId <= 0) {
            throw new IllegalArgumentException("Membership ID must be a positive number.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be blank.");
        }
        if (typeName == null || typeName.trim().isEmpty()) {
            throw new IllegalArgumentException("Type name must not be blank.");
        }
        if (borrowLimit <= 0) {
            throw new IllegalArgumentException("Borrowing limit must be greater than 0.");
        }
        this.membershipId = membershipId;
        this.name = name.trim();
        this.typeName = typeName;
        this.borrowLimit = borrowLimit;
        this.borrowedCount = 0;
    }

    // True when the member holds fewer items than the limit allows
    public boolean canBorrow() {
        return borrowedCount < borrowLimit;
    }

    // Call once after every successful loan
    public void addBorrowed() {
        borrowedCount++;
    }

    // Call once after a valid return
    public void removeBorrowed() {
        if (borrowedCount > 0) {
            borrowedCount--;
        }
    }

    // Children override this to add their own detail
    public String getExtraDetail() {
        return "";
    }

    // Showing all data
    public String getSummary() {
        String extra = getExtraDetail();
        String extraPart = extra.isEmpty() ? "" : " | " + extra;
        return typeName + " | ID: " + membershipId + " | Name: " + name
                + extraPart + " | Held: " + borrowedCount + "/" + borrowLimit;
    }

    // Read-only getters
    public int getMembershipId() { return membershipId; }
    public String getName() { return name; }
    public String getTypeName() { return typeName; }
    public int getBorrowLimit() { return borrowLimit; }
    public int getBorrowedCount() { return borrowedCount; }
}