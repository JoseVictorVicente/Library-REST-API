/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.exemplo.biblioteca.controller;

import com.exemplo.biblioteca.entity.Book;
import com.exemplo.biblioteca.service.BookService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author jvicente
 */

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    
    public BookController(BookService bookService){
        this.bookService = bookService;
    }
        @GetMapping
        public ResponseEntity<List<Book>> findAll(){
            return ResponseEntity.ok(bookService.findAll());
        }
        
        @GetMapping("/{id}")
        public ResponseEntity<Book> findById(@PathVariable Long id){
            return ResponseEntity.ok(bookService.findById(id));
        }
        
        @PostMapping
        public ResponseEntity<Book> create(@RequestBody Book book){
            return ResponseEntity.status(HttpStatus.CREATED).body(bookService.create(book));
        }
        
        @PutMapping("/{id}")
        public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book book){
            return ResponseEntity.ok(bookService.update(book, id));
        }
        
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable Long id){
            bookService.delete(id);
            return ResponseEntity.noContent().build();
        }
}
