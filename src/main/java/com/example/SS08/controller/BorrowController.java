package com.example.SS08.controller;

import com.example.SS08.dto.ApiResponse;
import com.example.SS08.dto.BorrowCreateDTO;
import com.example.SS08.dto.BorrowResponseDTO;
import com.example.SS08.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowService borrowService;

    @Autowired
    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BorrowResponseDTO>> createBorrow(@RequestBody @Valid BorrowCreateDTO dto) {
        BorrowResponseDTO responseDTO = borrowService.createBorrow(dto);
        
        ApiResponse<BorrowResponseDTO> successResponse = ApiResponse.<BorrowResponseDTO>builder()
                .success(true)
                .message("Borrow record created successfully")
                .data(responseDTO)
                .build();
        return new ResponseEntity<>(successResponse, HttpStatus.CREATED);
    }
}
