package org.example.books;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repo;

    public BookService(BookRepository repo) { this.repo = repo; }

    public void addBook(Book book) { repo.addBook(book); }
    public void updateBook(Book book) { repo.updateBook(book); }
    public Book getBook(String isbn) { return repo.getBook(isbn); }
    public List<Book> getAllBooks() { return repo.getAllBooks(); }
    public void deleteBook(String isbn) { repo.deleteBook(isbn); }
    public List<Book> searchBooks(String author) { return repo.searchByAuthor(author); }
}

