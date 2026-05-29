package com.ss08.library.controller;

import com.ss08.library.dto.BookCreateDTO;
import com.ss08.library.dto.BookUpdateStockDTO;
import com.ss08.library.entity.Book;
import com.ss08.library.service.BookService;
import jakarta.validation.Valid;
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

    @PatchMapping("/update/{id}")
    public ResponseEntity<String> updateStock(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto) {

        // Gọi Service xử lý
        bookService.updateBookStock(id, dto);

        // Trả về dòng chữ y hệt trong ảnh thành công
        return ResponseEntity.ok("Book stock updated successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return new ResponseEntity<>(book, HttpStatus.OK);
    }
}

