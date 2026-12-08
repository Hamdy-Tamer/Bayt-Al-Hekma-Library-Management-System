import items.LibraryItem;
import people.Member;

/**
 Stores the items and members and enforces every rule that involves both
 an item and a member (borrowing and returning).
 Methods print the reason when an action fails and change nothing.
 */
public class Library {
    private static final int CAPACITY = 10;

    private final LibraryItem[] items = new LibraryItem[CAPACITY];
    private int itemCount = 0;

    private final Member[] members = new Member[CAPACITY];
    private int memberCount = 0;

    // ---------- Registering ----------

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Cannot add item: no item was provided.");
            return false;
        }
        if (item.getCatalogueId() <= 0 || item.getTitle().trim().isEmpty()) {
            System.out.println("Cannot add item: invalid ID or title.");
            return false;
        }
        if (itemCount >= CAPACITY) {
            System.out.println("Cannot add item: the catalogue is full (" + CAPACITY + " items).");
            return false;
        }
        if (findItem(item.getCatalogueId()) != null) {
            System.out.println("Cannot add item: ID " + item.getCatalogueId() + " already exists.");
            return false;
        }
        items[itemCount++] = item;
        return true;
    }

    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Cannot register member: no member was provided.");
            return false;
        }
        if (member.getMembershipId() <= 0 || member.getName().trim().isEmpty()) {
            System.out.println("Cannot register member: invalid ID or name.");
            return false;
        }
        if (memberCount >= CAPACITY) {
            System.out.println("Cannot register member: the register is full (" + CAPACITY + " members).");
            return false;
        }
        if (findMember(member.getMembershipId()) != null) {
            System.out.println("Cannot register member: ID " + member.getMembershipId() + " already exists.");
            return false;
        }
        members[memberCount++] = member;
        return true;
    }

    // ---------- Finding ----------

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getCatalogueId() == id) {
                return items[i];
            }
        }
        return null;
    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMembershipId() == id) {
                return members[i];
            }
        }
        return null;
    }

    // ---------- Borrowing ----------

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Cannot borrow: no member with ID " + memberId + ".");
            return false;
        }
        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Cannot borrow: no item with ID " + itemId + ".");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("Cannot borrow: item " + itemId + " is already borrowed by member "
                    + item.getBorrowerId() + ".");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println("Cannot borrow: " + member.getName() + " has reached the limit of "
                    + member.getBorrowLimit() + " items.");
            return false;
        }
        if (!item.borrowBy(memberId)) {
            System.out.println("Cannot borrow: the item could not be assigned.");
            return false;
        }
        member.addBorrowed();
        return true;
    }

    // ---------- Returning ----------

    // Returns the late fee (0 or more), or -1 if the return failed
    public double returnItem(int memberId, int itemId, int daysLate) {
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Cannot return: no member with ID " + memberId + ".");
            return -1;
        }
        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Cannot return: no item with ID " + itemId + ".");
            return -1;
        }
        if (daysLate < 0) {
            System.out.println("Cannot return: late days cannot be negative.");
            return -1;
        }
        if (item.isAvailable()) {
            System.out.println("Cannot return: item " + itemId + " is not currently borrowed.");
            return -1;
        }
        if (item.getBorrowerId() != memberId) {
            System.out.println("Cannot return: item " + itemId + " is not held by member " + memberId + ".");
            return -1;
        }
        double fee = item.calculateLateFee(daysLate);
        if (!item.returnBy(memberId)) {
            System.out.println("Cannot return: the item could not be released.");
            return -1;
        }
        member.removeBorrowed();
        return fee;
    }

    // ---------- Displaying ----------

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items in the library yet.");
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members registered yet.");
            return;
        }
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
}