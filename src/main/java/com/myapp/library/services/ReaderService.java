package com.myapp.library.services;

import com.myapp.library.entities.Reader;
import com.myapp.library.exceptions.reader.ReaderExistsException;
import com.myapp.library.exceptions.reader.ReaderNotFoundException;
import com.myapp.library.repositories.ReaderRepository;
import dto.ReaderRequest;
import dto.ReaderResponse;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReaderService {

    private final ReaderRepository readerRepository;

    public List<ReaderResponse> getReaders() {
        List<Reader> readers = readerRepository.findAll();

        if (readers.isEmpty()) {
            throw new ReaderNotFoundException();
        }

        return readers.stream()
                .map(this::convertReaderToReaderResponse)
                .collect(Collectors.toList());
    }

    public ReaderResponse getReader(long id) {
        Reader reader = readerRepository.getReaderById(id).
                orElseThrow(() -> new ReaderNotFoundException(id));

        return convertReaderToReaderResponse(reader);
    }

    public ResponseEntity<ReaderResponse> addReader(ReaderRequest readerRequest) throws ReaderExistsException {
        if (readerRepository.findReaderByEmail(readerRequest.getEmail()) != null) {
            throw ReaderExistsException.forEmail(readerRequest.getEmail());
        } else if (readerRepository.findReaderByPhone(readerRequest.getPhone()) != null) {
            throw ReaderExistsException.forPhone(readerRequest.getPhone());
        }

        Reader reader = new Reader();

        reader.setFirstName(readerRequest.getFirstName());
        reader.setLastName(readerRequest.getLastName());
        reader.setEmail(readerRequest.getEmail());
        reader.setPhone(readerRequest.getPhone());
        readerRepository.save(reader);

        System.out.println(reader);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(reader.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    public ResponseEntity<ReaderResponse> updateReader(long id, ReaderRequest readerRequest) {

        Reader updatedReader = readerRepository.getReaderById(id)
                .orElseThrow(() -> new ReaderNotFoundException(id));
        updatedReader.setFirstName(readerRequest.getFirstName());
        updatedReader.setLastName(readerRequest.getLastName());
        updatedReader.setEmail(readerRequest.getEmail());
        updatedReader.setPhone(readerRequest.getPhone());
        readerRepository.save(updatedReader);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(updatedReader.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    public void deleteReader(long id) {
        readerRepository.deleteReaderById(id);
    }

    public ReaderResponse convertReaderToReaderResponse(Reader reader) {
        ReaderResponse readerResponse = new ReaderResponse();
        readerResponse.setId(reader.getId());
        readerResponse.setFirstName(reader.getFirstName());
        readerResponse.setLastName(reader.getLastName());
        readerResponse.setEmail(reader.getEmail());
        readerResponse.setPhone(reader.getPhone());
        readerResponse.setRegistrationDate(reader.getRegistrationDate());
        return readerResponse;
    }

    public ReaderService(ReaderRepository readerRepository) {
        this.readerRepository = readerRepository;
    }
}
