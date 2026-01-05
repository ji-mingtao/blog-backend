package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.entity.Like;
import com.blog.mapper.LikeMapper;
import com.blog.service.ILikeService;
import org.springframework.stereotype.Service;

/**
 * 点赞Service实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class LikeServiceImpl extends ServiceImpl<LikeMapper, Like> implements ILikeService {

    @Override
    public boolean removeByUserIdAndTarget(Long userId, Long targetId, Integer targetType) {
        LambdaQueryWrapper<Like> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Like::getUserId, userId)
                .eq(Like::getTargetId, targetId)
                .eq(Like::getTargetType, targetType);
        return remove(queryWrapper);
    }

    @Override
    public boolean existsByUserIdAndTarget(Long userId, Long targetId, Integer targetType) {
        LambdaQueryWrapper<Like> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Like::getUserId, userId)
                .eq(Like::getTargetId, targetId)
                .eq(Like::getTargetType, targetType);
        return count(queryWrapper) > 0;
    }

    @Override
    public long countByTarget(Long targetId, Integer targetType) {
        LambdaQueryWrapper<Like> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Like::getTargetId, targetId)
                .eq(Like::getTargetType, targetType);
        return count(queryWrapper);
    }

    @Override
    public void addLike(Long targetId, Integer targetType, Long userId) {
        // 先检查是否已经点赞
        if (!existsByUserIdAndTarget(userId, targetId, targetType)) {
            Like like = Like.builder()
                    .targetId(targetId)
                    .targetType(targetType)
                    .userId(userId)
                    .build();
            this.save(like);
        }
    }

    @Override
    public void cancelLike(Long targetId, Integer targetType, Long userId) {
        this.removeByUserIdAndTarget(userId, targetId, targetType);
    }

    @Override
    public boolean checkLike(Long targetId, Integer targetType, Long userId) {
        return this.existsByUserIdAndTarget(userId, targetId, targetType);
    }

}