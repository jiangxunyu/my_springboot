package com.jxy.my_springboot_project.elasticsearch.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

/**
 * @author jxy
 * @date 2021/9/1
 * @Description
 */
@Document(indexName = "book",createIndex = false)
@Data
@AllArgsConstructor
public class Book {

    @Id
    private String id;

    // title使用ik进行分词
    @Field(type = FieldType.Text,analyzer = "ik_max_word")
    private String title;

    //不被分词
    @Field(type= FieldType.Keyword)
    private String author;

    // releaseDate 不被分词，且不创建索引
    @Field(index = false,type = FieldType.Keyword)
    private String releaseDate;

    @Override
    public String toString() {
        return "Book{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", releaseDate='" + releaseDate + '\'' +
                '}';
    }
}
