package org.example.session8.service;

import org.example.session8.dto.BookCreateDTO;
import org.example.session8.dto.BookUpdateStockDTO;
import org.example.session8.entity.Book;

public interface BookService {

    Book createBook(BookCreateDTO dto);

    void updateBook(Long id, BookUpdateStockDTO dto);
}