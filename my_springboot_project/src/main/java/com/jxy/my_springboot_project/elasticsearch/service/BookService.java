package com.jxy.my_springboot_project.elasticsearch.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jxy.my_springboot_project.elasticsearch.domain.Book;
import org.springframework.data.domain.PageRequest;

import java.util.List;

/**
 * @author jxy
 * @date 2021/9/1
 * @Description
 */
public interface BookService {
    Book save(Book book);

    void delete(Book book);

    Iterable<Book> findAll();

    Page<Book> findByAuthor(String author, PageRequest pageRequest);

    Page<Book> findByTitle(String title, PageRequest pageRequest);

    List<Book> findByAuthor(String author);

    List<Book> findByTitle(String title);

}
