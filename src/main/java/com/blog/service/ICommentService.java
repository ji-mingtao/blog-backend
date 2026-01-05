package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.dto.CommentCreateDTO;
import com.blog.dto.CommentUpdateDTO;
import com.blog.dto.PageRequestDTO;
import com.blog.entity.Comment;
import com.blog.vo.CommentVO;
import com.blog.vo.PageResultVO;

import java.util.List;

/**
 * 评论Service接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface ICommentService extends IService<Comment> {

}