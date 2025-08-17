package task2.model;

import java.util.*;

public record Student(String name, List<Book> books) {
    public Student {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must be non-blank");
        }
        if (books == null) {
            throw new IllegalArgumentException("books must not be null");
        }
        if (books.size() < 5) {
            throw new IllegalArgumentException("student must have at least 5 books");
        }
        if (books.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("books must not contain null elements");
        }
        books = List.copyOf(books);
    }

    @Override
    public String toString() {
        return "Student{name='%s', books=%d}".formatted(name, books.size());
    }
}
