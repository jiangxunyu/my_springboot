package com.jxy.my_springboot_project.elasticsearch;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jxy.my_springboot_project.elasticsearch.domain.Book;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

/**
 * @author jxy
 * @date 2021/9/1
 * @Description
 */
public interface BookRepository extends ElasticsearchRepository<Book,String> {

    //这里面的方法不是随便定义的，要在父类方法中有对应的方法

    Page<Book> findByAuthor(String author, PageRequest pageRequest);

    Page<Book> findByTitle(String title, PageRequest pageRequest);

    List<Book> findByAuthor(String author);

    List<Book> findByTitle(String title);

}
