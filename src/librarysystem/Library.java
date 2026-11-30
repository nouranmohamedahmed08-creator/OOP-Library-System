package librarysystem;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/** Coordinates the catalog, members, borrowing, returns, and reports. */
public class Library {
    private final Map<String, LibraryItem> catalog = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final Set<String> borrowedIds = new LinkedHashSet<>();

    public void addItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        catalog.put(item.getId(), item);
    }

    public void addMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        if (members.containsKey(member.getMemberId())) {
            throw new IllegalArgumentException("A member with this ID already exists.");
        }
        members.put(member.getMemberId(), member);
    }

    public void borrowItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member " + memberId + " does not exist.");
        }
        if (item == null) {
            throw new LibraryException("Item " + itemId + " does not exist.");
        }
        if (item.isBorrowed() || borrowedIds.contains(itemId)) {
            throw new LibraryException("Item " + itemId + " is already out.");
        }
        if (!member.canBorrowMore()) {
            throw new LibraryException("Member " + memberId + " has reached the borrowing limit.");
        }

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);
    }

    public void returnItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member " + memberId + " does not exist.");
        }
        if (item == null) {
            throw new LibraryException("Item " + itemId + " does not exist.");
        }
        if (!member.holdsItemId(itemId)) {
            throw new LibraryException("Member " + memberId + " does not hold item " + itemId + ".");
        }

        member.removeBorrowedItem(item);
        item.markReturned();
        borrowedIds.remove(itemId);
    }

    public void listCatalog() {
        if (catalog.isEmpty()) {
            System.out.println("The catalog is empty.");
            return;
        }
        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    public void listAvailableItems() {
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (!item.isBorrowed()) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available items.");
        }
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (item.getTitle().toLowerCase().contains(title.toLowerCase())) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No item found with that title.");
        }
    }

    public void printReport() {
        Map<String, Integer> countsByType = new LinkedHashMap<>();
        for (LibraryItem item : catalog.values()) {
            countsByType.put(item.getType(), countsByType.getOrDefault(item.getType(), 0) + 1);
        }

        System.out.println("---------- REPORT ----------");
        System.out.println("Total items     : " + catalog.size());
        System.out.println("Currently out   : " + borrowedIds.size());
        System.out.println("Borrowed ids    : " + borrowedIds);
        System.out.println("Items by type   : " + countsByType);
        System.out.println("Total created   : " + LibraryItem.getTotalItemsCreated());
        System.out.println("----------------------------");
    }
}
