package librarysystem;

/** Checked exception for violations of library lending rules. */
public class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}
