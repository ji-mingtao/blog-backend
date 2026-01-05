package com.blog.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.annotation.RequiresPermission;
import com.blog.dto.PageRequestDTO;
import com.blog.dto.TagCreateDTO;
import com.blog.dto.TagUpdateDTO;
import com.blog.entity.Permission;
import com.blog.entity.Tag;
import com.blog.service.ITagService;
import com.blog.vo.PageResultVO;
import com.blog.vo.PermissionVO;
import com.blog.vo.ResponseVO;
import com.blog.vo.TagVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 标签Controller
 *
 * @author blog
 * @since 2024-05-04
 */
@RestController
@RequestMapping("/api/tags")
@io.swagger.v3.oas.annotations.tags.Tag(name = "标签管理", description = "标签相关接口")
public class TagController {

    @Autowired
    private ITagService tagService;


    @Operation(summary = "获取标签分页列表")
    @RequiresPermission("content:tag:list")
    @PostMapping("/page")
    public ResponseVO<PageResultVO<TagVO>> getTagsPage(
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer page,
            @Parameter(description = "每页条数") @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "搜索关键词") @RequestParam(required = false) String keyword) {

        return ResponseVO.ok(tagService.getTagsPage(page, pageSize, keyword));
    }

    @Operation(summary = "获取标签列表")
    @RequiresPermission("content:tag:list")
    @GetMapping("/list")
    public ResponseVO<List<TagVO>> getTags() {
        return ResponseVO.ok(tagService.getTags());
    }

    @Operation(summary = "创建标签")
    @RequiresPermission("content:tag:create")
    @PostMapping("/create")
    public ResponseVO<TagVO> createTag(@Validated @RequestBody TagCreateDTO tagCreateDTO) {
        return ResponseVO.ok(tagService.createTag(tagCreateDTO), "标签创建成功");
    }

    @Operation(summary = "更新标签")
    @RequiresPermission("content:tag:update")
    @PostMapping("/update")
    public ResponseVO<TagVO> updateTag(@Validated @RequestBody TagUpdateDTO tagUpdateDTO) {
        return ResponseVO.ok(tagService.updateTag(tagUpdateDTO), "标签更新成功");
    }

    @Operation(summary = "删除标签")
    @RequiresPermission("content:tag:delete")
    @DeleteMapping("delete/{id}")
    public ResponseVO<String> deleteTag(@PathVariable Long id) {
        tagService.deleteTag(id);
        return ResponseVO.ok("标签删除成功");
    }

    @Operation(summary = "获取标签详情")
    @RequiresPermission("content:tag:get")
    @GetMapping("get/{id}")
    public ResponseVO<TagVO> getTagById(@PathVariable Long id) {
        return ResponseVO.ok(tagService.getTagById(id));
    }

}