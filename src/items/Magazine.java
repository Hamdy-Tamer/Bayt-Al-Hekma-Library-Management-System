package items;


public class Magazine extends LibraryItem {
    private static final double DAILY_FEE = 0.25;

    private final int issueNumber;

    public Magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title, "Magazine", DAILY_FEE);
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Issue number must be greater than 0.");
        }
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() { return issueNumber; }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
}