package com.blog.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.dto.CommentCreateDTO;
import com.blog.dto.CommentUpdateDTO;
import com.blog.entity.Comment;
import com.blog.service.ICommentService;
import com.blog.vo.CommentVO;
import com.blog.vo.PageResultVO;
import com.blog.vo.ResponseVO;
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

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * CommentController集成测试
 *
 * @author blog
 * @since 2024-05-04
 */
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application.yml")
class CommentControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ICommentService commentService;

    @InjectMocks
    private CommentController commentController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(commentController).build();
    }

    @Test
    void testCreateComment() throws Exception {
        // 准备测试数据
        CommentCreateDTO commentCreateDTO = new CommentCreateDTO();
        commentCreateDTO.setArticleId(1L);
        commentCreateDTO.setContent("测试评论内容");

        // 创建评论
        Comment comment = new Comment();
        comment.setId(1L);
        comment.setArticleId(1L);
        comment.setContent("测试评论内容");
        comment.setUserId(1L);
        comment.setCreateTime(LocalDateTime.now());

        // 设置模拟行为
        when(commentService.save(any(Comment.class))).thenReturn(true);
        when(commentService.getById(1L)).thenReturn(comment);

        // 执行请求并验证结果
        mockMvc.perform(post("/api/comments")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"articleId\":1,\"content\":\"测试评论内容\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.content").value("测试评论内容"))
                .andExpect(jsonPath("$.data.articleId").value(1));
    }

    @Test
    void testGetCommentById() throws Exception {
        // 创建评论
        Comment comment = new Comment();
        comment.setId(1L);
        comment.setArticleId(1L);
        comment.setContent("测试评论内容");
        comment.setUserId(1L);
        comment.setCreateTime(LocalDateTime.now());

        // 设置模拟行为
        when(commentService.getById(1L)).thenReturn(comment);

        // 执行请求并验证结果
        mockMvc.perform(get("/api/comments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.content").value("测试评论内容"))
                .andExpect(jsonPath("$.data.articleId").value(1));
    }

    @Test
    void testUpdateComment() throws Exception {
        // 准备测试数据
        CommentUpdateDTO commentUpdateDTO = new CommentUpdateDTO();
        commentUpdateDTO.setContent("更新后的评论内容");

        // 创建评论
        Comment comment = new Comment();
        comment.setId(1L);
        comment.setArticleId(1L);
        comment.setContent("更新后的评论内容");
        comment.setUserId(1L);
        comment.setUpdateTime(LocalDateTime.now());

        // 设置模拟行为
        when(commentService.getById(1L)).thenReturn(comment);
        when(commentService.updateById(any(Comment.class))).thenReturn(true);

        // 执行请求并验证结果
        mockMvc.perform(put("/api/comments/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"content\":\"更新后的评论内容\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.content").value("更新后的评论内容"));
    }

    @Test
    void testDeleteComment() throws Exception {
        // 设置模拟行为
        when(commentService.removeById(1L)).thenReturn(true);

        // 执行请求并验证结果
        mockMvc.perform(delete("/api/comments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testGetCommentsByArticleId() throws Exception {
        // 创建评论列表
        Comment comment1 = new Comment();
        comment1.setId(1L);
        comment1.setArticleId(1L);
        comment1.setContent("测试评论1");
        comment1.setUserId(1L);
        comment1.setCreateTime(LocalDateTime.now());

        Comment comment2 = new Comment();
        comment2.setId(2L);
        comment2.setArticleId(1L);
        comment2.setContent("测试评论2");
        comment2.setUserId(2L);
        comment2.setCreateTime(LocalDateTime.now());

        List<Comment> comments = List.of(comment1, comment2);

        // 设置模拟行为
        when(commentService.listByArticleId(1L)).thenReturn(comments);

        // 执行请求并验证结果
        mockMvc.perform(get("/api/comments/article/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.data[0].content").value("测试评论1"))
                .andExpect(jsonPath("$.data[1].content").value("测试评论2"));
    }

    @Test
    void testGetCommentsPage() throws Exception {
        // 创建评论
        Comment comment = new Comment();
        comment.setId(1L);
        comment.setArticleId(1L);
        comment.setContent("测试评论内容");
        comment.setUserId(1L);
        comment.setCreateTime(LocalDateTime.now());

        // 创建分页结果
        Page<Comment> commentPage = new Page<>();
        commentPage.setTotal(1);
        commentPage.setCurrent(1);
        commentPage.setSize(10);
        commentPage.setRecords(Collections.singletonList(comment));

        // 设置模拟行为
        when(commentService.page(any(Page.class))).thenReturn(commentPage);

        // 执行请求并验证结果
        mockMvc.perform(get("/api/comments/page?page=1&size=10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.total").value(1))
                .andExpect(jsonPath("$.data.records.length()").value(1))
                .andExpect(jsonPath("$.data.records[0].content").value("测试评论内容"));
    }
}