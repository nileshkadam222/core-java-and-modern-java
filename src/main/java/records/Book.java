package records;

import java.util.Objects;

public record Book(String title, String author, int publicationYear) {
    public Book {
        title = Objects.requireNonNull(title, "title").strip();
        author = Objects.requireNonNull(author, "author").strip();
        if (title.isEmpty() || author.isEmpty()) {
            throw new IllegalArgumentException("title and author must not be blank");
        }
        if (publicationYear < 0) {
            throw new IllegalArgumentException("publicationYear must not be negative");
        }
    }
}
