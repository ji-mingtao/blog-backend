package com.blog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.dto.CommentCreateDTO;
import com.blog.dto.CommentUpdateDTO;
import com.blog.dto.PageRequestDTO;
import com.blog.entity.Comment;
import com.blog.mapper.CommentMapper;
import com.blog.mapper.FrontendUserMapper;
import com.blog.service.ICommentService;
import com.blog.vo.CommentVO;
import com.blog.vo.PageResultVO;
import com.blog.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 评论Service实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements ICommentService {

    @Autowired
    private FrontendUserMapper frontendUserMapper;

}