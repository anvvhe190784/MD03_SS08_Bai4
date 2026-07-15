package com.example.SS08.service.impl;

import com.example.SS08.dto.BookCreateDTO;
import com.example.SS08.dto.BookResponseDTO;
import com.example.SS08.dto.BookUpdateStockDTO;
import com.example.SS08.exception.ResourceNotFoundException;
import com.example.SS08.model.Book;
import com.example.SS08.repository.BookRepository;
import com.example.SS08.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    
    // Lấy đường dẫn gốc của dự án
    private static final String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads/";

    @Autowired
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public BookResponseDTO createBook(BookCreateDTO dto) {
        String fileName = null;
        MultipartFile file = dto.getCoverImage();

        if (file != null && !file.isEmpty()) {
            try {
                // Tạo tên file duy nhất (UUID) để tránh trùng lặp
                fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();

                // Tạo đường dẫn lưu file
                File destinationFile = new File(UPLOAD_DIR + fileName);

                // Tạo thư mục nếu chưa có
                if (!destinationFile.getParentFile().exists()) {
                    destinationFile.getParentFile().mkdirs();
                }

                // Lưu file (Hàm transferTo là hàm cốt lõi)
                file.transferTo(destinationFile);
            } catch (IOException e) {
                throw new RuntimeException("Could not store the file. Error: " + e.getMessage(), e);
            }
        }

        // Map DTO to Entity
        Book book = Book.builder()
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .stock(dto.getStock())
                .coverUrl(fileName)
                .build();

        Book savedBook = bookRepository.save(book);

        // Map Entity to Response DTO
        return BookResponseDTO.builder()
                .id(savedBook.getId())
                .title(savedBook.getTitle())
                .author(savedBook.getAuthor())
                .stock(savedBook.getStock())
                .coverUrl(savedBook.getCoverUrl())
                .build();
    }

    @Override
    public BookResponseDTO updateBook(Long id, BookUpdateStockDTO dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        book.setStock(dto.getStock());
        Book updatedBook = bookRepository.save(book);

        return BookResponseDTO.builder()
                .id(updatedBook.getId())
                .title(updatedBook.getTitle())
                .author(updatedBook.getAuthor())
                .stock(updatedBook.getStock())
                .coverUrl(updatedBook.getCoverUrl())
                .build();
    }

    @Override
    public BookResponseDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        return BookResponseDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .stock(book.getStock())
                .coverUrl(book.getCoverUrl())
                .build();
    }
}
