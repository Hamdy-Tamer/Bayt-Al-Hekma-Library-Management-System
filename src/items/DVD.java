package items;


public class DVD extends LibraryItem {
    private static final double DAILY_FEE = 1.00;

    private final int durationMinutes;

    public DVD(int catalogueId, String title, int durationMinutes) {
        super(catalogueId, title, "DVD", DAILY_FEE);
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0 minutes.");
        }
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }

    @Override
    public String getExtraDetail() {
        return "Duration: " + durationMinutes + " minutes";
    }
}