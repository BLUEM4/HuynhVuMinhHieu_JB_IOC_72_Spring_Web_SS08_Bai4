package com.ss08.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookUpdateStockDTO {

    @NotNull(message = "Stock is required")
    @Min(value = 0, message = "Stock must be a non-negative integer.")
    private Integer stock;
}