package com.blog.controller.admin;

import com.blog.dto.ArticleCreateDTO;
import com.blog.dto.ArticlePageDTO;
import com.blog.dto.ArticleUpdateDTO;
import com.blog.service.IArticleService;
import com.blog.vo.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 文章Controller
 *
 * @author blog
 * @since 2024-05-04
 */
@RestController
@RequestMapping("/api/articles")
@Tag(name = "文章管理", description = "文章相关接口")
public class ArticleController {

    @Autowired
    private IArticleService articleService;


    @Operation(summary = "获取文章列表")
    @PostMapping("page")
    public ResponseVO<PageResultVO<ArticleVO>> getArticlesPage(@Validated @RequestBody ArticlePageDTO articlePageDTO) {
        PageResultVO<ArticleVO> pageResultVO = articleService.getArticlesPage(articlePageDTO);
        return ResponseVO.ok(pageResultVO);
    }

    @Operation(summary = "创建文章")
    @PostMapping("create")
    public ResponseVO<ArticleVO> createArticle(@Validated @RequestBody ArticleCreateDTO articleCreateDTO) {
        // 后台发布
        articleCreateDTO.setAuthorId(null);
        articleCreateDTO.setIsBack(true);
        ArticleVO articleVO = articleService.createArticle(articleCreateDTO);
        return ResponseVO.ok(articleVO);
    }

    @Operation(summary = "更新文章")
    @PostMapping("/update")
    public ResponseVO<ArticleVO> updateArticle(@Validated @RequestBody ArticleUpdateDTO articleUpdateDTO) {
        ArticleVO articleVO = articleService.updateArticle(articleUpdateDTO);
        return ResponseVO.ok(articleVO);
    }

    @Operation(summary = "修改文章状态")
    @GetMapping("/updateStatus/{id}/{status}")
    public ResponseVO<String> updateArticleStatus(@PathVariable Long id, @PathVariable Integer status) {
        articleService.updateArticleStatus(id, status);
        return ResponseVO.ok("状态修改成功");
    }

    @Operation(summary = "获取文章详情")
    @GetMapping("/get/{id}")
    public ResponseVO<ArticleVO> getArticleById(@PathVariable Long id) {
        return ResponseVO.ok(articleService.getArticleById(id));
    }

    @Operation(summary = "删除文章")
    @DeleteMapping("/delete/{id}")
    public ResponseVO<String> deleteArticle(@PathVariable Long id) {
       articleService.deleteArticle(id);
        return ResponseVO.ok("文章删除成功");
    }

}