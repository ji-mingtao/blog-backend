package com.blog.controller.admin;

import com.blog.annotation.RequiresPermission;
import com.blog.dto.CategoryCreateDTO;
import com.blog.dto.CategoryUpdateDTO;
import com.blog.entity.Category;
import com.blog.service.ICategoryService;
import com.blog.vo.CategoryVO;
import com.blog.vo.PageResultVO;
import com.blog.vo.ResponseVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 分类Controller
 *
 * @author blog
 * @since 2024-05-04
 */
@RestController
@RequestMapping("/api/categories")
@Tag(name = "分类管理")
public class CategoryController {

    @Autowired
    private ICategoryService categoryService;


    @Operation(summary = "获取分类分页")
    @RequiresPermission("content:category:list")
    @PostMapping("/page")
    public ResponseVO<PageResultVO<CategoryVO>> getCategoriesPage(
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer page,
            @Parameter(description = "每页条数") @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "搜索关键词") @RequestParam(required = false) String keyword) {

        return ResponseVO.ok(categoryService.getCategoriesPage(page, pageSize, keyword));
    }

    @Operation(summary = "获取分类列表")
    @RequiresPermission("content:category:list")
    @GetMapping("list")
    public ResponseVO<List<CategoryVO>> getCategories() {
        return ResponseVO.ok(categoryService.getCategoriesVO());
    }

    @Operation(summary = "获取分类详情")
    @RequiresPermission("content:category:get")
    @GetMapping("get/{id}")
    public ResponseVO<CategoryVO> getCategory(@PathVariable Long id) {
        return ResponseVO.ok(categoryService.getCategoryById(id));
    }

    @Operation(summary = "创建分类")
    @RequiresPermission("content:category:create")
    @PostMapping("/create")
    public ResponseVO<CategoryVO> createCategory(@Validated @RequestBody CategoryCreateDTO categoryCreateDTO) {
        return ResponseVO.ok(categoryService.createCategory(categoryCreateDTO));
    }

    @Operation(summary = "更新分类")
    @RequiresPermission("content:category:update")
    @PostMapping("/update")
    public ResponseVO<CategoryVO> updateCategory(@Validated @RequestBody CategoryUpdateDTO categoryUpdateDTO) {
        return ResponseVO.ok(categoryService.updateCategory(categoryUpdateDTO));
    }

    @Operation(summary = "删除分类")
    @RequiresPermission("content:category:delete")
    @DeleteMapping("delete/{id}")
    public ResponseVO<String> deleteCategory(@PathVariable Long id) {
        boolean deleted = categoryService.removeById(id);
        if (!deleted) {
            return ResponseVO.fail("删除分类失败");
        }
        return ResponseVO.ok("删除分类成功");
    }

}