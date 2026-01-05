package com.blog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.dto.ArticleCreateDTO;
import com.blog.dto.ArticlePageDTO;
import com.blog.dto.ArticleUpdateDTO;
import com.blog.dto.PageRequestDTO;
import com.blog.entity.Article;
import com.blog.mapper.ArticleMapper;
import com.blog.service.IArticleService;
import com.blog.service.IArticleTagService;
import com.blog.service.ICategoryService;
import com.blog.vo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 文章Service实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements IArticleService {

    @Autowired
    private IArticleTagService articleTagService;
    @Autowired
    private ICategoryService categoryService;


    @Override
    public PageResultVO<ArticleVO> getArticlesPage(ArticlePageDTO articlePageDTO) {
        Page<Article> page = new Page<>(articlePageDTO.getPage(), articlePageDTO.getSize());
        LambdaQueryWrapper<Article> queryWrapper = new LambdaQueryWrapper<>();
        if (articlePageDTO.getTitle() != null) {
            queryWrapper.like(Article::getTitle, articlePageDTO.getTitle());
        }
        if (articlePageDTO.getCategoryId() != null) {
            queryWrapper.in(Article::getCategoryId, articlePageDTO.getCategoryId());
        }
        if (articlePageDTO.getTagId() != null) {
            List<Long> articleIds = articleTagService.listArticleIdsByTagId(articlePageDTO.getTagId());
            if (CollectionUtil.isNotEmpty(articleIds)) {
                queryWrapper.in(Article::getId, articleIds);
            }
        }
        if (articlePageDTO.getAuthorId() != null) {
            queryWrapper.eq(Article::getAuthorId, articlePageDTO.getAuthorId());
        }
        if (articlePageDTO.getStatus() != null) {
            queryWrapper.eq(Article::getStatus, articlePageDTO.getStatus());
        }
        if (articlePageDTO.getStartTime() != null && articlePageDTO.getEndTime() != null) {
            queryWrapper.between(Article::getCreateTime, articlePageDTO.getStartTime(), articlePageDTO.getEndTime());
        }
        queryWrapper.orderByDesc(Article::getIsTop, Article::getCreateTime);
        Page<Article> pageResult = this.page(page, queryWrapper);

        return new PageResultVO<>(
                pageResult.getTotal(),
                pageResult.getPages(),
                pageResult.getCurrent(),
                pageResult.getSize(),
                convertToListVO(
                        pageResult.getRecords()
                )
        );
    }

    @Transactional
    @Override
    public ArticleVO createArticle(ArticleCreateDTO articleCreateDTO) {
        // 保存文章信息
        Article article = Article.builder()
                .title(articleCreateDTO.getTitle())
                .content(articleCreateDTO.getContent())
                .summary(articleCreateDTO.getSummary())
                .coverImage(articleCreateDTO.getCoverImage())
                .categoryId(articleCreateDTO.getCategoryId())
                .status(articleCreateDTO.getStatus())
                .isBack(articleCreateDTO.getIsBack())
                .authorId(articleCreateDTO.getAuthorId())
                .isTop(articleCreateDTO.getIsTop())
                .allowComment(articleCreateDTO.getAllowComment())
                .viewCount(0)
                .likeCount(0)
                .commentCount(0)
                .collectCount(0)
                .build();

        if (articleCreateDTO.getStatus() == 1) {
            article.setPublishTime(LocalDateTime.now());
        }

        boolean saved = save(article);
        if (!saved) {
            throw new RuntimeException("创建文章失败");
        }

        // 保存文章标签信息
        articleTagService.saveOrUpdate(article.getId(), articleCreateDTO.getTagIds());

        return convertToVO(article);
    }

    @Transactional
    @Override
    public ArticleVO updateArticle(ArticleUpdateDTO articleUpdateDTO) {
        System.out.println("接收到的更新参数: " + articleUpdateDTO);
        Article article = getById(articleUpdateDTO.getId());
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        article.setTitle(articleUpdateDTO.getTitle());
        article.setContent(articleUpdateDTO.getContent());
        article.setSummary(articleUpdateDTO.getSummary());
        article.setCategoryId(articleUpdateDTO.getCategoryId());
        article.setCoverImage(articleUpdateDTO.getCoverImage());
        System.out.println("更新后的article: " + article);
        article.setStatus(articleUpdateDTO.getStatus());
        article.setIsTop(articleUpdateDTO.getIsTop());
        article.setAllowComment(articleUpdateDTO.getAllowComment());
        boolean updated = updateById(article);
        if (!updated) {
            throw new RuntimeException("更新文章失败");
        }

        // 更新文章标签信息
        if (CollectionUtil.isNotEmpty(articleUpdateDTO.getTagIds())) {
            articleTagService.saveOrUpdate(article.getId(), articleUpdateDTO.getTagIds());
        }

        return convertToVO(article);
    }

    @Override
    public ArticleVO getArticleById(Long id) {
        // 更新浏览量
        this.updateViewCount(id);
        // 查询文章信息
        Article article = getById(id);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        return convertToVO(article);
    }

    @Override
    public void deleteArticle(Long id) {
        // 删除文章
        boolean deleted = removeById(id);
        if (!deleted) {
            throw new RuntimeException("删除文章失败");
        }
        // 删除文章标签信息
        articleTagService.deleteByArticleId(id);

    }

    @Override
    @Transactional
    public void updateArticleStatus(Long id, Integer status) {
        Article article = getById(id);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }

        Integer currentStatus = article.getStatus();

        switch (status) {
            case 1:
                if (currentStatus == 0 || currentStatus == 2) {
                    article.setPublishTime(LocalDateTime.now());
                    article.setStatus(1);
                } else if (currentStatus == 1) {
                    log.warn("文章已发布，无需重复发布");
                } else {
                    throw new RuntimeException("文章状态不允许发布");
                }
                break;
            case 0:
                if (currentStatus == 0) {
                    log.warn("文章已是草稿，无需修改");
                } else {
                    throw new RuntimeException("文章已发布，不能改为草稿");
                }
                break;
            case 2:
                if (currentStatus == 1) {
                    article.setStatus(2);
                } else {
                    throw new RuntimeException("文章未发布，不能撤销");
                }
                break;
            default:
                throw new IllegalArgumentException("未知文章状态: " + status);
        }

        updateById(article);
    }

    private void updateViewCount(Long id) {
        Article article = getById(id);
        if (article != null) {
            article.setViewCount(article.getViewCount() + 1);
            updateById(article);
        }
    }

    public ArticleVO convertToVO(Article article) {
        ArticleVO articleVO = BeanUtil.copyProperties(article, ArticleVO.class);
        // 获取作者信息
        if (article.getAuthorId() != null) {
            // 获取作者信息
        }
        // 分类信息
        articleVO.setCategory(categoryService.getCategoryById(article.getCategoryId()));
        // 标签信息
        articleVO.setTags(articleTagService.listTagIdsByArticleId(article.getId()));

        return articleVO;
    }

    public List<ArticleVO> convertToListVO(List<Article> articles) {
        return articles.stream()
                .map(this::convertToVO)
                .toList();
    }
}