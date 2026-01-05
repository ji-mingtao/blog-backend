package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.entity.ArticleTag;
import com.blog.vo.TagVO;

import java.util.List;
import java.util.Map;

/**
 * 文章标签关联表Service接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface IArticleTagService extends IService<ArticleTag> {

    //保存or更新文件标签信息
    void saveOrUpdate(Long articleId, List<Long> tagIds);

    // 获取文章标签信息
    List<TagVO> listTagIdsByArticleId(Long articleId);

    // 删除文章标签信息
    void deleteByArticleId(Long articleId);

    // 根据标签信息获取文章
    List<Long> listArticleIdsByTagId(List<Long> tagId);

}