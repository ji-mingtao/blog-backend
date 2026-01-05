package com.blog.controller;

import com.blog.dto.LikeCreateDTO;
import com.blog.entity.Like;
import com.blog.service.ILikeService;
import com.blog.vo.ResponseVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * LikeController集成测试
 *
 * @author blog
 * @since 2024-05-04
 */
class LikeControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ILikeService likeService;

    @InjectMocks
    private LikeController likeController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(likeController).build();
    }

    @Test
    void testCreateLike() throws Exception {
        // 准备测试数据
        LikeCreateDTO likeCreateDTO = new LikeCreateDTO();
        likeCreateDTO.setTargetId(1L);
        likeCreateDTO.setTargetType(1);

        // 设置模拟行为
        when(likeService.save(any(Like.class))).thenReturn(true);

        // 执行请求并验证结果
        mockMvc.perform(post("/api/likes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"targetId\":1,\"targetType\":1}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("点赞成功"));
    }

    @Test
    void testDeleteLike() throws Exception {
        // 设置模拟行为
        when(likeService.removeByUserIdAndTarget(1L, 1L, 1)).thenReturn(true);

        // 执行请求并验证结果
        mockMvc.perform(delete("/api/likes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"targetId\":1,\"targetType\":1}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("取消点赞成功"));
    }

    @Test
    void testCheckLike() throws Exception {
        // 设置模拟行为
        when(likeService.existsByUserIdAndTarget(1L, 1L, 1)).thenReturn(true);

        // 执行请求并验证结果
        mockMvc.perform(get("/api/likes/check?targetId=1&targetType=1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value(true));
    }

    @Test
    void testGetLikeCount() throws Exception {
        // 设置模拟行为
        when(likeService.countByTarget(1L, 1)).thenReturn(10L);

        // 执行请求并验证结果
        mockMvc.perform(get("/api/likes/count?targetId=1&targetType=1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data").value(10));
    }
}