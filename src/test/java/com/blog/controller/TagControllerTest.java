package com.blog.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.dto.TagCreateDTO;
import com.blog.dto.TagUpdateDTO;
import com.blog.entity.Tag;
import com.blog.service.ITagService;
import com.blog.vo.TagVO;
import com.blog.vo.PageResultVO;
import com.blog.vo.ResponseVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * TagController集成测试
 *
 * @author blog
 * @since 2024-05-04
 */
class TagControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ITagService tagService;

    @InjectMocks
    private TagController tagController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(tagController).build();
    }

    @Test
    void testCreateTag() throws Exception {
        // 准备测试数据
        TagCreateDTO tagCreateDTO = new TagCreateDTO();
        tagCreateDTO.setName("测试标签");
        tagCreateDTO.setColor("#FF0000");

        // 创建标签
        Tag tag = new Tag();
        tag.setId(1L);
        tag.setName("测试标签");
        tag.setColor("#FF0000");

        // 设置模拟行为
        when(tagService.save(any(Tag.class))).thenReturn(true);
        when(tagService.getById(1L)).thenReturn(tag);

        // 执行请求并验证结果
        mockMvc.perform(post("/api/tags")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"测试标签\",\"color\":\"#FF0000\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.name").value("测试标签"))
                .andExpect(jsonPath("$.data.color").value("#FF0000"));
    }

    @Test
    void testGetTagById() throws Exception {
        // 创建标签
        Tag tag = new Tag();
        tag.setId(1L);
        tag.setName("测试标签");
        tag.setColor("#FF0000");

        // 设置模拟行为
        when(tagService.getById(1L)).thenReturn(tag);

        // 执行请求并验证结果
        mockMvc.perform(get("/api/tags/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.name").value("测试标签"))
                .andExpect(jsonPath("$.data.color").value("#FF0000"));
    }

    @Test
    void testUpdateTag() throws Exception {
        // 准备测试数据
        TagUpdateDTO tagUpdateDTO = new TagUpdateDTO();
        tagUpdateDTO.setName("更新后的标签");
        tagUpdateDTO.setColor("#00FF00");

        // 创建标签
        Tag tag = new Tag();
        tag.setId(1L);
        tag.setName("更新后的标签");
        tag.setColor("#00FF00");

        // 设置模拟行为
        when(tagService.getById(1L)).thenReturn(tag);
        when(tagService.updateById(any(Tag.class))).thenReturn(true);

        // 执行请求并验证结果
        mockMvc.perform(put("/api/tags/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"更新后的标签\",\"color\":\"#00FF00\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.name").value("更新后的标签"))
                .andExpect(jsonPath("$.data.color").value("#00FF00"));
    }

    @Test
    void testDeleteTag() throws Exception {
        // 设置模拟行为
        when(tagService.removeById(1L)).thenReturn(true);

        // 执行请求并验证结果
        mockMvc.perform(delete("/api/tags/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testGetTags() throws Exception {
        // 创建标签列表
        Tag tag1 = new Tag();
        tag1.setId(1L);
        tag1.setName("测试标签1");
        tag1.setColor("#FF0000");

        Tag tag2 = new Tag();
        tag2.setId(2L);
        tag2.setName("测试标签2");
        tag2.setColor("#00FF00");

        List<Tag> tags = List.of(tag1, tag2);

        // 设置模拟行为
        when(tagService.list()).thenReturn(tags);

        // 执行请求并验证结果
        mockMvc.perform(get("/api/tags"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.data[0].name").value("测试标签1"))
                .andExpect(jsonPath("$.data[1].name").value("测试标签2"));
    }

    @Test
    void testGetTagsPage() throws Exception {
        // 创建标签
        Tag tag = new Tag();
        tag.setId(1L);
        tag.setName("测试标签");
        tag.setColor("#FF0000");

        // 创建分页结果
        Page<Tag> tagPage = new Page<>();
        tagPage.setTotal(1);
        tagPage.setCurrent(1);
        tagPage.setSize(10);
        tagPage.setRecords(Collections.singletonList(tag));

        // 设置模拟行为
        when(tagService.page(any(Page.class))).thenReturn(tagPage);

        // 执行请求并验证结果
        mockMvc.perform(get("/api/tags/page?page=1&size=10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.total").value(1))
                .andExpect(jsonPath("$.data.records.length()").value(1))
                .andExpect(jsonPath("$.data.records[0].name").value("测试标签"));
    }
}