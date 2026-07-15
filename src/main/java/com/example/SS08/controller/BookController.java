package com.example.SS08.controller;

import com.example.SS08.dto.ApiResponse;
import com.example.SS08.dto.BookCreateDTO;
import com.example.SS08.dto.BookResponseDTO;
import com.example.SS08.dto.BookUpdateStockDTO;
import com.example.SS08.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<?>> createBook(@ModelAttribute @Valid BookCreateDTO dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error -> 
                errors.put(error.getField(), error.getDefaultMessage())
            );
            
            ApiResponse<Map<String, String>> errorResponse = ApiResponse.<Map<String, String>>builder()
                    .success(false)
                    .message("Validation failed")
                    .data(errors)
                    .build();
            return ResponseEntity.badRequest().body(errorResponse);
        }

        try {
            BookResponseDTO createdBook = bookService.createBook(dto);
            
            ApiResponse<BookResponseDTO> successResponse = ApiResponse.<BookResponseDTO>builder()
                    .success(true)
                    .message("Book created successfully")
                    .data(createdBook)
                    .build();
            return new ResponseEntity<>(successResponse, HttpStatus.CREATED);
        } catch (Exception e) {
            ApiResponse<String> exceptionResponse = ApiResponse.<String>builder()
                    .success(false)
                    .message("Failed to create book")
                    .data(e.getMessage())
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exceptionResponse);
        }
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<ApiResponse<BookResponseDTO>> updateBookStock(
            @PathVariable Long id,
            @RequestBody @Valid BookUpdateStockDTO dto) {
        
        BookResponseDTO updatedBook = bookService.updateBook(id, dto);
        
        ApiResponse<BookResponseDTO> successResponse = ApiResponse.<BookResponseDTO>builder()
                .success(true)
                .message("Book stock updated successfully")
                .data(updatedBook)
                .build();
        return ResponseEntity.ok(successResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookResponseDTO>> getBookById(@PathVariable Long id) {
        BookResponseDTO book = bookService.getBookById(id);
        
        ApiResponse<BookResponseDTO> successResponse = ApiResponse.<BookResponseDTO>builder()
                .success(true)
                .message("Book retrieved successfully")
                .data(book)
                .build();
        return ResponseEntity.ok(successResponse);
    }
}
