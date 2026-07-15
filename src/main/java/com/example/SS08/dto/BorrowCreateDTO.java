package com.example.SS08.dto;

import com.example.SS08.validation.ExistingBookId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowCreateDTO {

    @NotBlank(message = "Username is required")
    private String username;

    @NotNull(message = "Book ID is required")
    @ExistingBookId
    private Long bookId;
}
