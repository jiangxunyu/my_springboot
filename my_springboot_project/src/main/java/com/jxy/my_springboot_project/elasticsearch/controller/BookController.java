package com.jxy.my_springboot_project.elasticsearch.controller;

import com.jxy.my_springboot_project.elasticsearch.domain.Book;
import com.jxy.my_springboot_project.elasticsearch.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author jxy
 * @date 2021/9/1
 * @Description
 */
@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/add")
    public void add(@RequestBody Book book) {
        bookService.save(book);
    }

    @GetMapping("/get")
    public void get(){
        Iterable<Book> books = bookService.findAll();
        for (Book book : books) {
            System.out.println(book);
        }
    }

    @GetMapping("/findByAuthor")
    public List<Book> findByAuthor(@RequestParam String author){
        List<Book> byAuthor = bookService.findByAuthor(author);
        return byAuthor;
    }

    @GetMapping("/findByTitle")
    public List<Book> findByTitle(@RequestParam String title){
        List<Book> books = bookService.findByTitle(title);
        return books;
    }
}