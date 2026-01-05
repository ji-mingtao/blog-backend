package com.blog.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.dto.CategoryCreateDTO;
import com.blog.dto.CategoryUpdateDTO;
import com.blog.entity.Article;
import com.blog.entity.Category;
import com.blog.mapper.CategoryMapper;
import com.blog.service.ICategoryService;
import com.blog.vo.CategoryVO;
import com.blog.vo.PageResultVO;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 分类Service实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements ICategoryService {

    @Override
    public CategoryVO createCategory(CategoryCreateDTO categoryCreateDTO) {
        Category category = Category.builder()
                .name(categoryCreateDTO.getName())
                .description(categoryCreateDTO.getDescription())
                .icon(categoryCreateDTO.getIcon())
                .build();
        boolean saved = save(category);
        if (!saved) {
            throw new RuntimeException("创建分类失败");
        }
        return convertToVO(category);
    }

    @Override
    public CategoryVO updateCategory(CategoryUpdateDTO categoryUpdateDTO) {
        Category category = getById(categoryUpdateDTO.getId());
        if (category == null) {
            throw new RuntimeException("分类不存在");
        }
        category.setName(categoryUpdateDTO.getName());
        category.setDescription(categoryUpdateDTO.getDescription());
        category.setIcon(categoryUpdateDTO.getIcon());
        boolean updated = updateById(category);
        if (!updated) {
            throw new RuntimeException("更新分类失败");
        }
        return convertToVO(category);
    }

    @Override
    public CategoryVO getCategoryById(Long id) {
        Category category = getById(id);
        if (category == null) {
            throw new RuntimeException("分类不存在");
        }
        return convertToVO(category);
    }

    @Override
    public List<CategoryVO> getCategoriesVO() {
        return list().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public PageResultVO<CategoryVO> getCategoriesPage(Integer page, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Category> queryWrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like( Category::getName, keyword).or().like( Category::getDescription, keyword);
        }
        queryWrapper.orderByAsc(Category::getSort);
        Page<Category> tagPage = this.page(new Page<>(page, pageSize), queryWrapper);

        List<CategoryVO> categoryVOList = tagPage.getRecords().stream()
                .map(this::convertToVO)
                .toList();
        return new PageResultVO<>(categoryVOList, tagPage.getTotal(), pageSize, page);
    }

    @Override
    public Map<Long, CategoryVO> getCategoryMapByArticleList(List<Article> articles) {
        if (CollUtil.isEmpty(articles)) {
            return Collections.emptyMap();
        }

        // 1. 提取分类ID并去重
        Set<Long> categoryIds = articles.stream()
                .map(Article::getCategoryId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        if (CollUtil.isEmpty(categoryIds)) {
            return Collections.emptyMap();
        }

        // 2. 批量查询分类
        List<Category> categories = this.listByIds(categoryIds);

        // 3. 转为 Map<categoryId, CategoryVO>
        return categories.stream()
                .collect(Collectors.toMap(
                        Category::getId,
                        this::convertToVO
                ));
    }


    /**
     * 转换为VO
     */
    public CategoryVO convertToVO(Category category) {
        return CategoryVO.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .icon(category.getIcon())
                .articleCount(category.getArticleCount())
                .createTime(category.getCreateTime())
                .updateTime(category.getUpdateTime())
                .build();
    }

    @Override
    public List<CategoryVO> getFrontendCategoryList() {
        LambdaQueryWrapper<Category> queryWrapper = new LambdaQueryWrapper<>();
        // 只查询有效分类
        queryWrapper.eq(Category::getDeleted, 0);
        // 按排序字段升序
        queryWrapper.orderByAsc(Category::getSort);
        
        List<Category> categories = this.list(queryWrapper);
        return categories.stream().map(this::convertToVO).toList();
    }
}