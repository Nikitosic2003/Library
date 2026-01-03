package com.myapp.library.repositories;

import com.myapp.library.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, String> {
    Optional<Book> getBookById(long id);

    Optional<Book> getBookByIsbn(String isbn);

    void removeBookById(long id);

    Optional<Book> getBookByTitleAndAuthor(String title, String author);
}
