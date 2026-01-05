package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.entity.ArticleCollection;
import com.blog.mapper.ArticleCollectionMapper;
import com.blog.service.IArticleCollectionService;
import org.springframework.stereotype.Service;

/**
 * 文章收藏Service实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class CollectionServiceImpl extends ServiceImpl<ArticleCollectionMapper, ArticleCollection> implements IArticleCollectionService {

    @Override
    public boolean removeByUserIdAndArticleId(Long userId, Long articleId) {
        LambdaQueryWrapper<ArticleCollection> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ArticleCollection::getUserId, userId)
                .eq(ArticleCollection::getArticleId, articleId);
        return remove(queryWrapper);
    }

    @Override
    public boolean existsByUserIdAndArticleId(Long userId, Long articleId) {
        LambdaQueryWrapper<ArticleCollection> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ArticleCollection::getUserId, userId)
                .eq(ArticleCollection::getArticleId, articleId);
        return count(queryWrapper) > 0;
    }

    @Override
    public long countByArticleId(Long articleId) {
        LambdaQueryWrapper<ArticleCollection> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ArticleCollection::getArticleId, articleId);
        return count(queryWrapper);
    }

}
