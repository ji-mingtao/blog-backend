package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.dto.PageRequestDTO;
import com.blog.entity.ArticleCollection;
import com.blog.vo.ArticleListVO;
import com.blog.vo.PageResultVO;

/**
 * 文章收藏服务接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface IArticleCollectionService extends IService<ArticleCollection> {

    /**
     * 根据用户ID和文章ID删除收藏
     *
     * @param userId    用户ID
     * @param articleId 文章ID
     * @return 是否删除成功
     */
    boolean removeByUserIdAndArticleId(Long userId, Long articleId);

    /**
     * 检查用户是否收藏了指定文章
     *
     * @param userId    用户ID
     * @param articleId 文章ID
     * @return 是否已收藏
     */
    boolean existsByUserIdAndArticleId(Long userId, Long articleId);

    /**
     * 根据文章ID统计收藏数量
     *
     * @param articleId 文章ID
     * @return 收藏数量
     */
    long countByArticleId(Long articleId);
}
