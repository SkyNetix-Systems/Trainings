package com.skynetix.bookmgmt.service;

import com.skynetix.bookmgmt.dto.BookRequest;
import com.skynetix.bookmgmt.dto.BookResponse;
import com.skynetix.bookmgmt.entity.Book;
import com.skynetix.bookmgmt.repository.BookRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) { this.repository = repository; }

    @PreAuthorize("hasAuthority('book:read')")
    public List<BookResponse> findAll() {
        return repository.findAll().stream()
                .map(book -> new BookResponse(book.getId(), book.getTitle(), book.getAuthor()))
                .toList();
    }

    @PreAuthorize("hasAuthority('book:write')")
    public BookResponse create(BookRequest request) {
        Book saved = repository.save(new Book(request.title(), request.author()));
        return new BookResponse(saved.getId(), saved.getTitle(), saved.getAuthor());
    }
}
