package com.example.ss12ex01.service;

import com.example.ss12ex01.exception.BookNotFoundException;
import com.example.ss12ex01.exception.InvalidBookException;
import com.example.ss12ex01.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public BookService() {
        // Pre-populate some books for easy testing and nice demonstration
        createBook(new Book(null, "Clean Code", "Robert C. Martin", 45.0));
        createBook(new Book(null, "Design Patterns", "Erich Gamma", 55.0));
        createBook(new Book(null, "Refactoring", "Martin Fowler", 50.0));
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public Book getBookById(Long id) {
        return findBookById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with ID: " + id));
    }

    public Book createBook(Book book) {
        validateBook(book);
        book.setId(idGenerator.getAndIncrement());
        books.add(book);
        return book;
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book existingBook = getBookById(id); // throws BookNotFoundException if not found
        validateBook(updatedBook);

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());

        return existingBook;
    }

    public Book deleteBook(Long id) {
        Book bookToDelete = getBookById(id); // throws BookNotFoundException if not found
        books.remove(bookToDelete);
        return bookToDelete;
    }

    private Optional<Book> findBookById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return books.stream()
                .filter(b -> id.equals(b.getId()))
                .findFirst();
    }

    private void validateBook(Book book) {
        if (book == null) {
            throw new InvalidBookException("Book data cannot be null");
        }
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new InvalidBookException("Book title is required");
        }
        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            throw new InvalidBookException("Book author is required");
        }
        if (book.getPrice() == null || book.getPrice() <= 0) {
            throw new InvalidBookException("Book price must be a positive number greater than 0");
        }
    }
}
