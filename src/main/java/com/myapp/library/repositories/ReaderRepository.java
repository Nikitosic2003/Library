package com.myapp.library.repositories;

import com.myapp.library.entities.Reader;
import dto.ReaderRequest;
import dto.ReaderResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReaderRepository extends JpaRepository<Reader, String> {
    Optional<Reader> findById(long id);

    void deleteReaderById(long id);

    Reader findReaderByEmail(String email);

    Reader findReaderByPhone(String phone);

    Optional<Reader> getReaderById(long id);
}
