package org.example.C;

import java.util.Objects;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int year;
    private final int pages;

    public Book(String isbn, String title, String author, int year, int pages) {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN не может быть пустым");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Автор не может быть пустым");
        }
        if (year < 1450 || year > 2026) {
            throw new IllegalArgumentException("Год издания должен быть в диапазоне 1450..2026");
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть больше 0");
        }
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.pages = pages;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) return true;
        if (object == null || object.getClass() != getClass()) return false;
        Book other = (Book) object;
        return Objects.equals(isbn, other.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "Book{isbn='" + isbn + "', title='" + title + "', author='" + author + "', year=" + year + ", pages=" + pages + "}";
    }
}
