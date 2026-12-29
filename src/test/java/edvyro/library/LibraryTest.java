package edvyro.library;
import java.io.IOException;
import java.nio.file.Files;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Three example tests (they pass). Write at least ten more, one behaviour per test, in the same style:
 * Arrange (set up), Act (one call), Assert (check). Ideas are listed at the bottom and in test_plan.xlsx.
 */
class LibraryTest {
    private static final LocalDate TODAY = LocalDate.of(2026, 12, 7);
    private Library library;
    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        library = new Library(CsvStore.load(Path.of("src/test/resources/library-records-sample.csv")).books());
    }

    @Test
    @DisplayName("Borrowing an available book marks it borrowed by that member")
    void borrowAvailableBook() {
        Book book = library.borrow("B001", "M101", TODAY);

        assertFalse(book.isAvailable());
        assertEquals("M101", book.getBorrowerId());
    }

    @Test
    @DisplayName("The sample file loads six books with no warnings")
    void loadSample() {
        LoadResult result = CsvStore.load(Path.of("src/test/resources/library-records-sample.csv"));

        assertEquals(6, result.books().size());
        assertTrue(result.warnings().isEmpty());
    }

    @Test
    @DisplayName("A missing file gives no books and one warning")
    void missingFile() {
        LoadResult result = CsvStore.load(Path.of("src/test/resources/no-such-file.csv"));

        assertTrue(result.books().isEmpty());
        assertEquals(1, result.warnings().size());
    }


@Test
@DisplayName("Due date is exactly 14 days after borrowing")
void dueDateIsFourteenDaysAfterBorrowing() {
    Book book = library.borrow("B001", "M101", TODAY);

    assertEquals(TODAY.plusDays(14), book.getDueDate());
}

@Test
@DisplayName("Another member cannot borrow an already borrowed book")
void anotherMemberCannotBorrowBorrowedBook() {
    assertThrows(LibraryException.class,
            () -> library.borrow("B002", "M101", TODAY));
}

@Test
@DisplayName("Returning an available book is refused")
void returningAvailableBookIsRefused() {
    assertThrows(LibraryException.class,
            () -> library.giveBack("B001"));
}

@Test
@DisplayName("Returning a borrowed book clears borrower and due date")
void returningBorrowedBookClearsDetails() {
    Book book = library.giveBack("B002");

    assertTrue(book.isAvailable());
    assertNull(book.getBorrowerId());
    assertNull(book.getDueDate());
}


@Test
@DisplayName("An empty CSV file loads without crashing")
void emptyFileLoadsWithoutCrashing() throws IOException {
    Path file = tempDir.resolve("empty.csv");
    Files.writeString(file, "");

    LoadResult result = CsvStore.load(file);

    assertTrue(result.books().isEmpty());
}

@Test
@DisplayName("A header-only CSV file loads no books without warnings")
void headerOnlyFileLoadsWithoutWarnings() throws IOException {
    Path file = tempDir.resolve("header-only.csv");
    Files.writeString(file, CsvStore.HEADER);

    LoadResult result = CsvStore.load(file);

    assertTrue(result.books().isEmpty());
    assertTrue(result.warnings().isEmpty());
}


@Test
@DisplayName("A bad date row is skipped with its line number in the warning")
void badDateRowIsSkippedWithWarning() {
    Path file = Path.of("src/test/resources/bad-date.csv");

    LoadResult result = CsvStore.load(file);

    assertEquals(2, result.books().size());
    assertTrue(result.books().stream()
            .anyMatch(book -> book.getId().equals("B001")));
    assertTrue(result.books().stream()
            .anyMatch(book -> book.getId().equals("B003")));
    assertTrue(result.warnings().stream()
            .anyMatch(w -> w.contains("Line 3")));
}



@Test
@DisplayName("Duplicate book IDs keep the first book and produce a warning")
void duplicateIdKeepsFirstBook() {
    Path file = Path.of("src/test/resources/duplicate-id.csv");

    LoadResult result = CsvStore.load(file);

    assertEquals(2, result.books().size());
    assertTrue(result.warnings().stream()
            .anyMatch(w -> w.contains("duplicate")));
}


    // Ideas (write a test for each; some of them will FAIL because the code has bugs - that is the point):
    // - the due date is exactly 14 days after the borrow date
    // - a book borrowed by one member cannot be borrowed by another (assertThrows)
    // - returning a book that is not borrowed is refused
    // - returning a borrowed book clears the borrower and the due date
    // - search ignores upper and lower case, and searches authors too
    // - an empty file (0 bytes) loads no books and does not crash
    // - a header-only file loads no books and gives no warnings
    // - a row with a bad date is skipped with a warning that has its line number
    // - a duplicate ID keeps the FIRST book and gives a warning
    // - a row with the wrong number of columns is skipped
    // - save then load gives the same books (use @TempDir Path dir)
    // - overdue lists only borrowed books due before today, earliest first
    // - an unknown book ID and a bad member ID are refused
}
