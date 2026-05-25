package org.example.books.graphql;

import com.coxautodev.graphql.tools.GraphQLMutationResolver;
import org.example.books.Book;
import org.example.books.BookService;
import org.springframework.stereotype.Component;

@Component
public class BookMutationResolver implements GraphQLMutationResolver {

    private final BookService service;

    public BookMutationResolver(BookService service) {
        this.service = service;
    }

    public Book addBook(String isbn, String title, String author, Float price) {
        Book book = new Book(isbn, title, author, price);
        service.addBook(book);
        return book;
    }

    public Boolean deleteBook(String isbn) {
        service.deleteBook(isbn);
        return true;
    }
}
