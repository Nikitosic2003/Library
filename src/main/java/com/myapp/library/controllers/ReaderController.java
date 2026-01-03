package com.myapp.library.controllers;

import com.myapp.library.entities.Reader;
import com.myapp.library.services.ReaderService;
import dto.ReaderRequest;
import dto.ReaderResponse;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/api/readers")
public class ReaderController {

    private final ReaderService readerService;

    @GetMapping()
    public List<ReaderResponse> getReaders() {
        return readerService.getReaders();
    }

    @GetMapping("/{id}")
    public ReaderResponse getReader(@PathVariable("id") long idd) {
        return readerService.getReader(idd);
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<ReaderResponse> addReader(
            @RequestHeader(name = "X-COM-PERSIST", required = true) String headerPersist,
            @RequestHeader(name = "X-COM-LOCATION", required = false) String headerLocation,
            @Valid @RequestBody ReaderRequest readerRequest) throws Exception
    {
        return readerService.addReader(readerRequest);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReaderResponse> updateReader(
            @RequestHeader(name = "X-COM-PERSIST", required = true) String headerPersist,
            @RequestHeader(name = "X-COM-LOCATION", required = false) String headerLocation,
            @PathVariable("id")long idd,
            @Valid @RequestBody ReaderRequest readerRequest)
    {
        return readerService.updateReader(idd, readerRequest);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void deleteReader(@PathVariable("id") long idd) {
        readerService.deleteReader(idd);
    }

    public ReaderController(ReaderService readerService) {
        this.readerService = readerService;
    }
}
