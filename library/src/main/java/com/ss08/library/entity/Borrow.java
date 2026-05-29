package com.ss08.library.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "borrows")
@Data
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @Column(name = "book_id")
    private Long bookId;
}