package org.example.books;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class BookRepository {
    private final Map<String, Book> books = new ConcurrentHashMap<>();

    public void addBook(Book book) { books.put(book.getIsbn(), book); }
    public void updateBook(Book book) { books.put(book.getIsbn(), book); }
    public Book getBook(String isbn) { return books.get(isbn); }
    public List<Book> getAllBooks() { return new ArrayList<>(books.values()); }
    public void deleteBook(String isbn) { books.remove(isbn); }
    public List<Book> searchByAuthor(String author) {
        return books.values().stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }
}

