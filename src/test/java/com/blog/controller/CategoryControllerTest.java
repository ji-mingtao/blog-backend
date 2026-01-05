package com.blog.controller;

import com.blog.entity.Category;
import com.blog.service.ICategoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * CategoryController集成测试
 *
 * @author blog
 * @since 2024-05-04
 */
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application.yml")
class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ICategoryService categoryService;

    @BeforeEach
    void setUp() {
        // 清除之前的测试数据
        categoryService.remove(null);
        
        // 生成测试数据
        generateTestData();
    }
    
    /**
     * 生成测试数据
     */
    private void generateTestData() {
        Category category = new Category();
        category.setName("测试分类");
        category.setDescription("测试分类描述");
        category.setIcon("test-icon");
        categoryService.save(category);
        
        Category category2 = new Category();
        category2.setName("测试分类2");
        category2.setDescription("测试分类描述2");
        category2.setIcon("test-icon2");
        categoryService.save(category2);
    }

    @Test
    void testCreateCategory() throws Exception {
        // 执行请求并验证结果
        mockMvc.perform(post("/api/categories")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"新建分类\",\"description\":\"新建分类描述\",\"icon\":\"new-icon\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.name").value("新建分类"))
                .andExpect(jsonPath("$.data.description").value("新建分类描述"))
                .andExpect(jsonPath("$.data.icon").value("new-icon"));
    }

    @Test
    void testGetCategoryById() throws Exception {
        // 执行请求并验证结果
        mockMvc.perform(get("/api/categories/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.name").value("测试分类"))
                .andExpect(jsonPath("$.data.description").value("测试分类描述"))
                .andExpect(jsonPath("$.data.icon").value("test-icon"));
    }

    @Test
    void testUpdateCategory() throws Exception {
        // 执行请求并验证结果
        mockMvc.perform(put("/api/categories/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"更新后的分类\",\"description\":\"更新后的分类描述\",\"icon\":\"updated-icon\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.name").value("更新后的分类"))
                .andExpect(jsonPath("$.data.description").value("更新后的分类描述"))
                .andExpect(jsonPath("$.data.icon").value("updated-icon"));
    }

    @Test
    void testDeleteCategory() throws Exception {
        // 执行请求并验证结果
        mockMvc.perform(delete("/api/categories/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testGetCategories() throws Exception {
        // 执行请求并验证结果
        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.data[0].name").value("测试分类"))
                .andExpect(jsonPath("$.data[1].name").value("测试分类2"));
    }

    @Test
    void testGetCategoriesPage() throws Exception {
        // 执行请求并验证结果
        mockMvc.perform(get("/api/categories/page?page=1&size=10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.total").value(2))
                .andExpect(jsonPath("$.data.records.length()").value(2))
                .andExpect(jsonPath("$.data.records[0].name").isNotEmpty());
    }
}