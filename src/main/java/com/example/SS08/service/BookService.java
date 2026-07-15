package com.example.SS08.service;

import com.example.SS08.dto.BookCreateDTO;
import com.example.SS08.dto.BookResponseDTO;
import com.example.SS08.dto.BookUpdateStockDTO;

public interface BookService {
    BookResponseDTO createBook(BookCreateDTO dto);
    BookResponseDTO updateBook(Long id, BookUpdateStockDTO dto);
    BookResponseDTO getBookById(Long id);
}
