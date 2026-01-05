package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.dto.TagCreateDTO;
import com.blog.dto.TagUpdateDTO;
import com.blog.entity.Tag;
import com.blog.vo.PageResultVO;
import com.blog.vo.TagVO;

import java.util.List;

/**
 * 标签Service接口
 *
 * @author blog
 * @since 2024-05-04
 */
public interface ITagService extends IService<Tag> {

    /**
     * 获取标签分页列表
     *
     * @param page     页码
     * @param pageSize 页大小
     * @param keyword  搜索关键字
     * @return {@link PageResultVO<Tag>} 标签分页列表
     */
    PageResultVO<TagVO> getTagsPage(Integer page, Integer pageSize, String keyword);

    /**
     * 创建标签
     *
     * @param tagCreateDTO 标签创建DTO
     * @return {@link TagVO} 标签VO
     */
    TagVO createTag(TagCreateDTO tagCreateDTO);

    /**
     * 更新标签
     *
     * @param tagUpdateDTO 标签更新DTO
     * @return {@link TagVO} 标签VO
     */
    TagVO updateTag(TagUpdateDTO tagUpdateDTO);

    /**
     * 删除标签
     *
     * @param id 标签ID
     */
    void deleteTag(Long id);

    /**
     * 获取标签详情
     *
     * @param id 标签ID
     * @return {@link TagVO} 标签VO
     */
    TagVO getTagById(Long id);

    /**
     * 获取标签列表
     *
     * @return {@link List<TagVO>} 标签列表
     */
    List<TagVO> getTags();

    /**
     * 获取标签列表
     */
    List<TagVO> getTagByIds(List<Long> ids);
}