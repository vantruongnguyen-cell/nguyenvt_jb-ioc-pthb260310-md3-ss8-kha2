package org.example.session8.controller;

import jakarta.validation.Valid;
import org.example.session8.dto.BookCreateDTO;
import org.example.session8.dto.BookUpdateStockDTO;
import org.example.session8.entity.Book;
import org.example.session8.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<Book> createBook(
            @ModelAttribute BookCreateDTO dto
    ) throws Exception {

        Book book = bookService.createBook(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(book);
    }
    @PatchMapping("/update/{id}")
    public ResponseEntity<String> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto
    ) {

        bookService.updateBook(id, dto);

        return ResponseEntity.ok(
                "Book stock updated successfully"
        );
    }
}