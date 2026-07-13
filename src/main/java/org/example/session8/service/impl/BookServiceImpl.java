package org.example.session8.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.session8.dto.BookCreateDTO;
import org.example.session8.dto.BookUpdateStockDTO;
import org.example.session8.entity.Book;
import org.example.session8.exception.ResourceNotFoundException;
import org.example.session8.repository.BookRepository;
import org.example.session8.service.BookService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public Book createBook(BookCreateDTO dto) {
        return null;
    }

    @Override
    public void updateBook(Long id, BookUpdateStockDTO dto) {

        Book book = bookRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Book with id " + id + " not found"
                        )
                );

        book.setStock(dto.getStock());

        bookRepository.save(book);
    }
}