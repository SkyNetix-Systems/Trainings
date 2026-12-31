package com.skynetix.bookmgmt.repository;

import com.skynetix.bookmgmt.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {}
