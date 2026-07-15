package com.example.SS08.service;

import com.example.SS08.dto.BorrowCreateDTO;
import com.example.SS08.dto.BorrowResponseDTO;

public interface BorrowService {
    BorrowResponseDTO createBorrow(BorrowCreateDTO dto);
}
