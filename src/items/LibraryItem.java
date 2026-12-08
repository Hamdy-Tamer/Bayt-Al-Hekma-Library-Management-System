package items;

// Abstract parent of every library item (Book, Magazine, DVD).

public abstract class LibraryItem {
    private static final int NO_BORROWER = 0;

    private final int catalogueId;
    private final String title;
    private final String typeName;
    private final double dailyLateFee;
    private int borrowerId;

    protected LibraryItem(int catalogueId, String title, String typeName, double dailyLateFee) {
        if (catalogueId <= 0) {
            throw new IllegalArgumentException("Catalogue ID must be a positive number.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title must not be blank.");
        }
        if (typeName == null || typeName.trim().isEmpty()) {
            throw new IllegalArgumentException("Type name must not be blank.");
        }
        if (dailyLateFee < 0) {
            throw new IllegalArgumentException("Daily late fee must not be negative.");
        }
        this.catalogueId = catalogueId;
        this.title = title.trim();
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
        this.borrowerId = NO_BORROWER;
    }

    // True when nobody holds the item
    public boolean isAvailable() {
        return borrowerId == NO_BORROWER;
    }

    // Records the borrower. Returns false, with no change, if invalid or already held
    public boolean borrowBy(int memberId) {
        if (memberId <= 0 || !isAvailable()) {
            return false;
        }
        borrowerId = memberId;
        return true;
    }

    // Clears the borrower only if this member holds the item, otherwise no change
    public boolean returnBy(int memberId) {
        if (memberId <= 0 || isAvailable() || borrowerId != memberId) {
            return false;
        }
        borrowerId = NO_BORROWER;
        return true;
    }

    // Daily fee multiplied by the number of late days
    public double calculateLateFee(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late must not be negative.");
        }
        return dailyLateFee * daysLate;
    }

    // Each child supplies its own extra detail text
    public abstract String getExtraDetail();

    // Showing all data
    public String getSummary() {
        String status = isAvailable() ? "Available" : "Borrowed by member " + borrowerId;
        return typeName + " | ID: " + catalogueId + " | Title: " + title
                + " | " + getExtraDetail() + " | " + status;
    }

    // Read-only getters
    public int getCatalogueId() { return catalogueId; }
    public String getTitle() { return title; }
    public String getTypeName() { return typeName; }
    public double getDailyLateFee() { return dailyLateFee; }
    public int getBorrowerId() { return borrowerId; }
}