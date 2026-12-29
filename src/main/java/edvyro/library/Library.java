package edvyro.library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * A finished-looking library service written by a hurried teammate.
 * It compiles and the three example tests pass, but it has bugs. Your tests should find them.
 */
public class Library {
    public static final int LOAN_DAYS = 14;

    private final Map<String, Book> books = new LinkedHashMap<>();

    public Library(Collection<Book> initial) {
        for (Book b : initial) {
            books.put(b.getId(), b);
        }
    }

    public List<Book> all() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> find(String id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book borrow(String bookId, String memberId, LocalDate today) {
        Book book = find(bookId).orElseThrow(() -> new LibraryException("No book with ID " + bookId));
        if (memberId == null || !memberId.matches("M\\d{3}")) {
            throw new LibraryException("Member IDs look like M014");
        }
       if (!book.isAvailable()) {
    throw new LibraryException("This book is already borrowed");
}
        book.markBorrowed(memberId, today.plusDays(LOAN_DAYS));
        return book;
    }

    public Book giveBack(String bookId) {
    Book book = find(bookId).orElseThrow(() -> new LibraryException("No book with ID " + bookId));

    if (book.isAvailable()) {
        throw new LibraryException("This book is not borrowed");
    }

    book.markReturned();
    return book;
}

    public List<Book> search(String text) {
        List<Book> found = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().contains(text) || b.getAuthor().contains(text)) {
                found.add(b);
            }
        }
        return found;
    }

    public List<Book> overdue(LocalDate today) {
        return books.values().stream()
                .filter(b -> !b.isAvailable() && b.getDueDate().isBefore(today))
                .sorted(Comparator.comparing(Book::getDueDate))
                .toList();
    }
}
