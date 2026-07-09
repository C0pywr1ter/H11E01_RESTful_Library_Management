package de.tum.ise.controller;

import de.tum.ise.model.Book;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class BookController {
    // TODO Part 2: Add all required attributes and implement the constructor

    private final List<Book> books;
    private final WebClient webClient = WebClient.create("http://localhost:8080");



    public BookController() {
        this.books = new ArrayList<>();
    }

    // Helper method
    private void updateLocalBook(Book updatedBook, Consumer<List<Book>> booksConsumer) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(updatedBook.getId())) {
                books.set(i, updatedBook);
                break;
            }
        }
        booksConsumer.accept(new ArrayList<>(books));
    }

    public void addBook(Book book, Consumer<List<Book>> booksConsumer) {
        // TODO Part 2.2: Make an HTTP POST request to create a book.
        webClient.post()
                .uri("books")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(book)
                .retrieve()
                .bodyToMono(Book.class)
                .subscribe(a->{
                        books.add(book);
                updateLocalBook(book, booksConsumer);
                });
    }

    public void updateBook(Book book, Consumer<List<Book>> booksConsumer) {
        // TODO Part 2.2: Make an HTTP PUT request to update a book.
        webClient.put()
                .uri("books/"+book.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(book)
                .retrieve()
                .bodyToMono(Book.class)
                .subscribe(updatedBook -> {
                    updateLocalBook(updatedBook, booksConsumer);
                });
    }

    public void deleteBook(Book book, Consumer<List<Book>> booksConsumer) {
        // TODO Part 2.2: Make an HTTP DELETE request to delete a book.
        webClient.delete()
                .uri("books/" + book.getId())
                .retrieve()
                .bodyToMono(Void.class)
                .doOnSuccess(unused -> {
                    // This runs when the request completes successfully, even with no body
                    books.removeIf(b -> b.getId().equals(book.getId()));
                    booksConsumer.accept(new ArrayList<>(books));
                })
                .subscribe();
    }

    public void getAllBooks(String author, Book.Genre genre, Consumer<List<Book>> booksConsumer) {
        // TODO Part 2.2 and 3: Make an HTTP GET request to fetch books.
        webClient.get()
                .uri(uriBuilder ->
                {if(author != null && !author.isBlank()) uriBuilder.queryParam("author", author);
                    if(genre != null) uriBuilder.queryParam("genre", genre); return uriBuilder.build();})
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Book>>() {})
                .subscribe(booksConsumer);
        // The URI should include 'author' and 'genre' as query parameters if they are not null/blank.
    }

    public void checkoutBook(Book book, Consumer<List<Book>> booksConsumer) {
        // TODO Part 2.1: Make an HTTP POST request to the checkout endpoint.
        webClient.post()
                .uri("books/"+book.getId()+"/checkout")
                .retrieve()
                .bodyToMono(Book.class)
                .subscribe(updatedBook -> {
                    updateLocalBook(updatedBook, booksConsumer);
                });
        // On success, the server returns the updated book. Use the `updateLocalBook` helper.
    }

    public void returnBook(Book book, Consumer<List<Book>> booksConsumer) {
        // TODO Part 2.1: Make an HTTP POST request to the return endpoint.
        webClient.post()
                .uri("books/"+book.getId()+"/return")
                .retrieve()
                .bodyToMono(Book.class)
                .subscribe(updatedBook -> {
                    updateLocalBook(updatedBook, booksConsumer);
                });
        // On success, the server returns the updated book. Use the `updateLocalBook` helper.
    }
}