package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.dto.TagCreateDTO;
import com.blog.dto.TagUpdateDTO;
import com.blog.entity.Tag;
import com.blog.mapper.TagMapper;
import com.blog.service.ITagService;
import com.blog.vo.PageResultVO;
import com.blog.vo.TagVO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 标签Service实现类
 *
 * @author blog
 * @since 2024-05-04
 */
@Service
public class TagServiceImpl extends ServiceImpl<TagMapper,Tag> implements ITagService {

    @Override
    public PageResultVO<TagVO> getTagsPage(Integer page, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Tag> queryWrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like( Tag::getName, keyword).or().like( Tag::getDescription, keyword);
        }
        queryWrapper.orderByAsc(Tag::getSort);
        Page<Tag> tagPage = this.page(new Page<>(page, pageSize), queryWrapper);

        return new PageResultVO<>(
                tagPage.getTotal(),
                tagPage.getPages(),
                tagPage.getCurrent(),
                tagPage.getSize(),
                tagPage.getRecords().stream()
                        .map(this::convertToVO)
                        .toList()
        );
    }

    @Override
    public TagVO createTag(TagCreateDTO tagCreateDTO) {
        Tag tag = Tag.builder()
                .name(tagCreateDTO.getName())
                .description(tagCreateDTO.getDescription())
                .color(tagCreateDTO.getColor())
                .sort(tagCreateDTO.getSort())
                .status(1)
                .build();
        boolean save = this.save(tag);
        if (!save) {
            throw new RuntimeException("创建标签失败");
        }

        return convertToVO(tag);
    }

    @Override
    public TagVO updateTag(TagUpdateDTO tagUpdateDTO) {
        // 实现更新标签逻辑
        Tag tag = this.getById(tagUpdateDTO.getId());
        if (tag != null) {
            tag.setName(tagUpdateDTO.getName());
            tag.setColor(tagUpdateDTO.getColor());
            boolean updated = this.updateById(tag);
            if (!updated) {
                throw new RuntimeException("更新标签失败");
            }
            return convertToVO(tag);

        } else {
            throw new RuntimeException("标签不存在");
        }
    }

    @Override
    public void deleteTag(Long id) {
        this.removeById(id);
    }

    @Override
    public TagVO getTagById(Long id) {
        Tag tag = this.getById(id);
        if (tag != null) {
            return convertToVO(tag);
        } else {
            throw new RuntimeException("标签不存在");
        }
    }

    @Override
    public List<TagVO> getTags() {
        // 实现获取标签列表逻辑
        List<Tag> tags = this.list();
        return tags.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public List<TagVO> getTagByIds(List<Long> ids) {
        List<Tag> tags = baseMapper.selectByIds(ids);
        return tags.stream().map(this::convertToVO).collect(Collectors.toList());
    }


    /**
     * 转换为VO
     */
    private TagVO convertToVO(Tag tag) {
        return TagVO.builder()
                .id(tag.getId())
                .name(tag.getName())
                .color(tag.getColor())
                .articleCount(0)
                .createTime(tag.getCreateTime())
                .updateTime(tag.getUpdateTime())
                .build();
    }
}