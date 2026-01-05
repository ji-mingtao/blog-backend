package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.dto.ArticleCreateDTO;
import com.blog.dto.ArticlePageDTO;
import com.blog.dto.ArticleUpdateDTO;
import com.blog.dto.PageRequestDTO;
import com.blog.entity.Article;
import com.blog.vo.ArticleListVO;
import com.blog.vo.ArticleVO;
import com.blog.vo.PageResultVO;

/**
 * 文章Service接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface IArticleService extends IService<Article> {

    /**
     * 获取文章分页列表（后台）
     */
    PageResultVO<ArticleVO> getArticlesPage(ArticlePageDTO articlePageDTO);

    /**
     * 创建文章
     */
    ArticleVO createArticle(ArticleCreateDTO articleCreateDTO);

    /**
     * 更新文章
     */
    ArticleVO updateArticle(ArticleUpdateDTO articleUpdateDTO);

    /**
     * 获取文章详情
     */
    ArticleVO getArticleById(Long id);

    /**
     * 删除文章
     */
    void deleteArticle(Long id);

    /**
     * 更新文章状态
     */
    void updateArticleStatus(Long id, Integer status);

}