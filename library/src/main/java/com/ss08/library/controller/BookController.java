package com.ss08.library.controller;

import com.ss08.library.dto.BookCreateDTO;
import com.ss08.library.entity.Book;
import com.ss08.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<Book> createBook(@ModelAttribute BookCreateDTO dto) {
        Book savedBook = bookService.createBook(dto);
        return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
    }
}