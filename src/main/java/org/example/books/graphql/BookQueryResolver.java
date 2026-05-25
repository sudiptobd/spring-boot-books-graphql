package org.example.books.graphql;

import com.coxautodev.graphql.tools.GraphQLQueryResolver;
import org.example.books.Book;
import org.example.books.BookService;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class BookQueryResolver implements GraphQLQueryResolver {

    private final BookService service;

    public BookQueryResolver(BookService service) {
        this.service = service;
    }

    public Book getBook(String isbn) {
        return service.getBook(isbn);
    }

    public List<Book> getBooks() {
        return service.getAllBooks();
    }
}
