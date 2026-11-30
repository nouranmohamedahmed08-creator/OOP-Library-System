package librarysystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Represents a registered library member and the items they currently hold. */
public class Member {
    private final String memberId;
    private String name;
    private int maxAllowed;
    private final List<LibraryItem> borrowedItems = new ArrayList<>();

    public Member(String memberId, String name, int maxAllowed) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
        this.memberId = memberId.trim();
        setName(name);
        setMaxAllowed(maxAllowed);
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be empty.");
        }
        this.name = name.trim();
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public void setMaxAllowed(int maxAllowed) {
        if (maxAllowed <= 0) {
            throw new IllegalArgumentException("Maximum allowed must be positive.");
        }
        if (maxAllowed < borrowedItems.size()) {
            throw new IllegalArgumentException("Maximum cannot be less than the current borrowed count.");
        }
        this.maxAllowed = maxAllowed;
    }

    public int getBorrowedCount() {
        return borrowedItems.size();
    }

    public boolean canBorrowMore() {
        return borrowedItems.size() < maxAllowed;
    }

    public List<LibraryItem> getBorrowedItems() {
        return Collections.unmodifiableList(borrowedItems);
    }

    void addBorrowedItem(LibraryItem item) {
        borrowedItems.add(item);
    }

    boolean removeBorrowedItem(LibraryItem item) {
        return borrowedItems.remove(item);
    }

    boolean holdsItemId(String itemId) {
        for (LibraryItem item : borrowedItems) {
            if (item.getId().equals(itemId)) {
                return true;
            }
        }
        return false;
    }
}
