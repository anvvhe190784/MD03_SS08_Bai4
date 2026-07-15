package com.example.SS08.service;

import com.example.SS08.dto.BookCreateDTO;
import com.example.SS08.dto.BookResponseDTO;

public interface BookService {
    BookResponseDTO createBook(BookCreateDTO dto);
}
