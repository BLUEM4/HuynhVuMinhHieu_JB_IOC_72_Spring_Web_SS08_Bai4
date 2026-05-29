package com.ss08.library.controller;

import com.ss08.library.dto.BorrowCreateDTO;
import com.ss08.library.entity.Borrow;
import com.ss08.library.repository.BorrowRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    @Autowired
    private BorrowRepository borrowRepository;

    @PostMapping
    public ResponseEntity<Borrow> createBorrow(@Valid @RequestBody BorrowCreateDTO dto) {
        Borrow borrow = new Borrow();
        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        Borrow savedBorrow = borrowRepository.save(borrow);
        return new ResponseEntity<>(savedBorrow, HttpStatus.CREATED);
    }
}