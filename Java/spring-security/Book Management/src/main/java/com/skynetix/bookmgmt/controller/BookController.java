package com.skynetix.bookmgmt.controller;

import com.skynetix.bookmgmt.dto.BookRequest;
import com.skynetix.bookmgmt.dto.BookResponse;
import com.skynetix.bookmgmt.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;
    public BookController(BookService bookService) { this.bookService = bookService; }

    @GetMapping
    public List<BookResponse> findAll() { return bookService.findAll(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse create(@Valid @RequestBody BookRequest request) {
        return bookService.create(request);
    }
}
