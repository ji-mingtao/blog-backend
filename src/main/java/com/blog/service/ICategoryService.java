package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.dto.CategoryCreateDTO;
import com.blog.dto.CategoryUpdateDTO;
import com.blog.entity.Article;
import com.blog.entity.Category;
import com.blog.vo.CategoryVO;
import com.blog.vo.PageResultVO;

import java.util.List;
import java.util.Map;

/**
 * 分类Service接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface ICategoryService extends IService<Category> {
    /**
     * 创建分类
     *
     * @param categoryCreateDTO 分类创建DTO
     * @return 分类VO
     */
    CategoryVO createCategory(CategoryCreateDTO categoryCreateDTO);

    /**
     * 更新分类
     *
     * @param categoryUpdateDTO 分类更新DTO
     * @return 分类VO
     */
    CategoryVO updateCategory(CategoryUpdateDTO categoryUpdateDTO);

    /**
     * 获取分类详情
     *
     * @param id 分类ID
     * @return 分类VO
     */
    CategoryVO getCategoryById(Long id);

    /**
     * 获取分类列表
     *
     * @return 分类VO列表
     */
    List<CategoryVO> getCategoriesVO();

    /**
     * 获取分类分页列表
     *
     * @param page     页码
     * @param pageSize 页大小
     * @param keyword  关键词
     * @return 分类分页列表
     */
    PageResultVO<CategoryVO> getCategoriesPage(Integer page, Integer pageSize, String keyword);

    Map<Long, CategoryVO> getCategoryMapByArticleList(List<Article> articles);

    /**
     * 获取分类列表（前台）
     */
    List<CategoryVO> getFrontendCategoryList();
}