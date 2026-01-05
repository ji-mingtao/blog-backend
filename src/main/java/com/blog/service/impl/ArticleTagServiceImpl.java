package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.entity.ArticleTag;
import com.blog.mapper.ArticleTagMapper;
import com.blog.service.IArticleTagService;
import com.blog.service.ITagService;
import com.blog.vo.TagVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 文章标签关联表Service实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class ArticleTagServiceImpl extends ServiceImpl<ArticleTagMapper, ArticleTag> implements IArticleTagService {

    @Autowired
    private ITagService tagService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveOrUpdate(Long articleId, List<Long> tagIds) {

        // 1. 查询数据库中已有的 tagId
        List<Long> dbTagIds = this.lambdaQuery()
                .eq(ArticleTag::getArticleId, articleId)
                .list()
                .stream()
                .map(ArticleTag::getTagId)
                .toList();

        // 2. 计算需要删除的 tagId（数据库有，传参没有）
        List<Long> toDelete = dbTagIds.stream()
                .filter(tagId -> !tagIds.contains(tagId))
                .toList();

        // 3. 计算需要新增的 tagId（传参有，数据库没有）
        List<Long> toInsert = tagIds.stream()
                .filter(tagId -> !dbTagIds.contains(tagId))
                .toList();

        // 4. 删除多余的关联
        if (!toDelete.isEmpty()) {
            this.lambdaUpdate()
                    .eq(ArticleTag::getArticleId, articleId)
                    .in(ArticleTag::getTagId, toDelete)
                    .remove();
        }

        // 5. 批量新增缺失的关联
        if (!toInsert.isEmpty()) {
            List<ArticleTag> insertList = toInsert.stream()
                    .map(tagId -> ArticleTag.builder()
                            .articleId(articleId)
                            .tagId(tagId)
                            .build())
                    .toList();

            this.saveBatch(insertList);
        }
    }

    @Override
    public List<TagVO> listTagIdsByArticleId(Long articleId) {
        LambdaQueryWrapper<ArticleTag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ArticleTag::getArticleId, articleId);
        List<ArticleTag> articleTags = baseMapper.selectList(queryWrapper);
        if (articleTags.isEmpty()) {
            return null;
        }

        return tagService.getTagByIds(articleTags.stream().map(ArticleTag::getTagId).toList());
    }

    @Override
    public void deleteByArticleId(Long articleId) {
       LambdaQueryWrapper<ArticleTag> queryWrapper = new LambdaQueryWrapper<>();
       queryWrapper.eq(ArticleTag::getArticleId, articleId);
       baseMapper.delete(queryWrapper);
    }

    @Override
    public List<Long> listArticleIdsByTagId(List<Long> tagId) {
        LambdaQueryWrapper<ArticleTag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(ArticleTag::getTagId, tagId);
        return baseMapper.selectList(queryWrapper).stream().map(ArticleTag::getArticleId).collect(Collectors.toList());
    }

}