/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.exemplo.biblioteca.service;

import com.exemplo.biblioteca.entity.Book;
import com.exemplo.biblioteca.repository.BookRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author jvicente
 */

@Service
public class BookService {
    private final BookRepository bookRepository;
    
    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }
    
    
    public List<Book> findAll() {
        return bookRepository.findAll();
    }
            
    public Book findById(Long id){
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found: " + id));
    }
    
    public Book create(Book book){
        return bookRepository.save(book);
    }
            
    public Book update(Book book, Long id){
        Book existing = findById(id);
        existing.setName(book.getName());
        existing.setDescription(book.getDescription());
        return bookRepository.save(existing);
    }
    
    public void delete(Long id){
        bookRepository.deleteById(id);
    }
}
