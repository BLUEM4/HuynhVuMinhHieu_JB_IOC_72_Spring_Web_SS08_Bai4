package com.ss08.library.dto;

import com.ss08.library.validation.ExistingBookId;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BorrowCreateDTO {

    @NotBlank(message = "Username không được để trống")
    private String username;


    @ExistingBookId
    private Long bookId;
}