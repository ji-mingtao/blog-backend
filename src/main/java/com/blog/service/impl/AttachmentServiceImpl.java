package com.blog.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.entity.Attachment;
import com.blog.mapper.AttachmentMapper;
import com.blog.service.IAttachmentService;
import org.springframework.stereotype.Service;

/**
 * 附件Service实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class AttachmentServiceImpl extends ServiceImpl<AttachmentMapper, Attachment> implements IAttachmentService {

}