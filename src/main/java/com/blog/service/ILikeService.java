package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.entity.Like;

/**
 * 点赞Service接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface ILikeService extends IService<Like> {

    /**
     * 根据用户ID、目标ID和目标类型删除点赞记录
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 是否删除成功
     */
    boolean removeByUserIdAndTarget(Long userId, Long targetId, Integer targetType);

    /**
     * 检查用户是否已经点赞了指定目标
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 是否已经点赞
     */
    boolean existsByUserIdAndTarget(Long userId, Long targetId, Integer targetType);

    /**
     * 根据目标ID和类型统计点赞数量
     *
     * @param targetId   目标ID
     * @param targetType 目标类型
     * @return 点赞数量
     */
    long countByTarget(Long targetId, Integer targetType);

    /**
     * 添加点赞
     */
    void addLike(Long targetId, Integer targetType, Long userId);

    /**
     * 取消点赞
     */
    void cancelLike(Long targetId, Integer targetType, Long userId);

    /**
     * 检查是否已点赞
     */
    boolean checkLike(Long targetId, Integer targetType, Long userId);
}