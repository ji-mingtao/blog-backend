package com.blog.controller;

import com.blog.dto.CollectionCreateDTO;
import com.blog.entity.ArticleCollection;
import com.blog.service.IArticleCollectionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * CollectionController集成测试
 *
 * @author blog
 * @since 2024-05-04
 */
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application.yml")
class CollectionControllerTest {

    private MockMvc mockMvc;

    @Mock
    private IArticleCollectionService collectionService;

    @InjectMocks
    private ArticleCollectionController collectionController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(collectionController).build();
    }

    @Test
    void testCreateCollection() throws Exception {
        // 准备测试数据
        CollectionCreateDTO collectionCreateDTO = new CollectionCreateDTO();
        collectionCreateDTO.setArticleId(1L);

        // 创建收藏
        ArticleCollection collection = new ArticleCollection();
        collection.setId(1L);
        collection.setArticleId(1L);
        collection.setUserId(1L);

        // 设置模拟行为
        when(collectionService.save(any(ArticleCollection.class))).thenReturn(true);

        // 执行请求并验证结果
        mockMvc.perform(post("/api/collections")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"articleId\":1}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("收藏成功"));
    }

    @Test
    void testDeleteCollection() throws Exception {
        // 设置模拟行为
        when(collectionService.removeByUserIdAndArticleId(1L, 1L)).thenReturn(true);

        // 执行请求并验证结果
        mockMvc.perform(delete("/api/collections/article/1?userId=1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("取消收藏成功"));
    }

    @Test
    void testCheckCollection() throws Exception {
        // 设置模拟行为
        when(collectionService.existsByUserIdAndArticleId(1L, 1L)).thenReturn(true);

        // 执行请求并验证结果
        mockMvc.perform(get("/api/collections/check?articleId=1&userId=1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value(true));
    }

    @Test
    void testGetCollectionCount() throws Exception {
        // 设置模拟行为
        when(collectionService.countByArticleId(1L)).thenReturn(5L);

        // 执行请求并验证结果
        mockMvc.perform(get("/api/collections/count?articleId=1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value(5));
    }
}