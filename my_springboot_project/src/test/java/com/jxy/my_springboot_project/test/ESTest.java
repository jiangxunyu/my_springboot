package com.jxy.my_springboot_project.test;

import com.jxy.my_springboot_project.elasticsearch.domain.Book;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.index.query.QueryStringQueryBuilder;
import org.elasticsearch.index.query.TermQueryBuilder;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.elasticsearch.core.*;
import org.springframework.data.elasticsearch.core.query.NativeSearchQuery;
import org.springframework.data.elasticsearch.core.query.NativeSearchQueryBuilder;
import org.springframework.test.context.junit4.SpringRunner;

/**
 * @author jxy
 * @date 2021/9/2
 * @Description
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class ESTest {

    @Autowired
    private ElasticsearchTemplate elasticsearchTemplate;

    @Autowired
    private ElasticsearchRestTemplate elasticsearchRestTemplate;

    @Autowired
    private ElasticsearchOperations elasticsearchOperations;

    /**
     * 顶层接口就是SearchQuery，通过withQuery设置查询条件，
     *
     * BoolQueryBuilder boolQuery = new BoolQueryBuilder();
     * if(StringUtils.isNotBlank(baseVo.getType())){
     * boolQuery.must(QueryBuilders.termQuery("ftype", baseVo.getType()));
     * }
     * if(StringUtils.isNotBlank(baseVo.getMap_id())){
     * boolQuery.must(QueryBuilders.termQuery("map_id", baseVo.getMap_id()));
     * }
     * SearchQuery sq = new NativeSearchQueryBuilder().withQuery(boolQuery).build();
     * sq.setPageable(PageRequest.of(baseVo.getPage()-1,baseVo.getSize()));
     * sq.addSort(Sort.by("gen_date").descending());
     * List<HotPoints> divisions = elasticsearchOperations.queryForPage(sq, HotPoints.class).getContent();
     */
    @Test
    public void queryItemDoc() {
        // 少年去和所有field进行匹配
        QueryStringQueryBuilder queryStringQueryBuilder = QueryBuilders.queryStringQuery("江");
        // 查询条件SearchQuery是接口，只能实例化实现类。
        NativeSearchQuery searchQuery = new NativeSearchQuery(queryStringQueryBuilder);
        SearchHits<Book> bookSearchHits = elasticsearchTemplate.search(searchQuery, Book.class);
        for (SearchHit<Book> bookSearchHit : bookSearchHits) {
            System.out.println(bookSearchHit);
        }
    }

    @Test
    public void test(){
        TermQueryBuilder termQueryBuilder = QueryBuilders.termQuery("studentSex"/*字段名*/, "女"/*值*/);
        NativeSearchQueryBuilder nativeSearchQueryBuilder = new NativeSearchQueryBuilder();
        NativeSearchQuery searchQuery = nativeSearchQueryBuilder.withQuery(termQueryBuilder).build();
        SearchHits<Book> search = elasticsearchOperations.search(searchQuery, Book.class);
    }
}
