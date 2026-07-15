package com.example.SS08.service.impl;

import com.example.SS08.dto.BorrowCreateDTO;
import com.example.SS08.dto.BorrowResponseDTO;
import com.example.SS08.model.Borrow;
import com.example.SS08.repository.BorrowRepository;
import com.example.SS08.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository borrowRepository;

    @Autowired
    public BorrowServiceImpl(BorrowRepository borrowRepository) {
        this.borrowRepository = borrowRepository;
    }

    @Override
    public BorrowResponseDTO createBorrow(BorrowCreateDTO dto) {
        Borrow borrow = Borrow.builder()
                .username(dto.getUsername())
                .bookId(dto.getBookId())
                .build();

        Borrow savedBorrow = borrowRepository.save(borrow);

        return BorrowResponseDTO.builder()
                .id(savedBorrow.getId())
                .username(savedBorrow.getUsername())
                .bookId(savedBorrow.getBookId())
                .build();
    }
}
