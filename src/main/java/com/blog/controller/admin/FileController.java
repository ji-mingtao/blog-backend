package com.blog.controller.admin;

import com.blog.config.FileUploadConfig;
import com.blog.vo.ResponseVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * 文件管理
 *
 * @author jimingtao
 */
@RestController
@RequestMapping("/api/files")
@Tag(name = "文件管理")
public class FileController {

    @Autowired
    private FileUploadConfig fileUploadConfig;

    /**
     * 上传文件
     */
    @Operation(summary = "上传文件")
    @PostMapping("/upload")
    public ResponseVO<String> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // 1. 基础校验
            if (file == null || file.isEmpty()) {
                return ResponseVO.fail("文件不能为空");
            }

            if (file.getSize() > fileUploadConfig.getMaxSize()) {
                return ResponseVO.fail("文件大小超过限制");
            }

            // 2. 解析上传根路径（支持相对路径）
            String uploadPath = resolveUploadPath();
            File rootDir = new File(uploadPath);

            // 3. 日期目录
            String datePath = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
            File saveDir = new File(rootDir, datePath);

            if (!saveDir.exists() && !saveDir.mkdirs()) {
                return ResponseVO.fail("创建上传目录失败");
            }

            // 4. 文件名
            String originalName = file.getOriginalFilename();
            String suffix = ".jpg";
            if (originalName != null && originalName.lastIndexOf(".") > -1) {
                suffix = originalName.substring(originalName.lastIndexOf("."));
            }

            String fileName = UUID.randomUUID().toString().replace("-", "") + suffix;
            File destFile = new File(saveDir, fileName);

            // 5. 保存文件
            file.transferTo(destFile);

            // 6. 返回给前端的 filePath（不是磁盘路径）
            String filePath = datePath + "/" + fileName;
            // 将文件路径放在message字段中返回
            return ResponseVO.ok(filePath, filePath);

        } catch (IOException e) {
            return ResponseVO.fail("文件上传失败：" + e.getMessage());
        }
    }

    /**
     * 文件预览 / 获取文件内容
     */
    @Operation(summary = "文件预览")
    @GetMapping("/preview")
    public void preview(
            @RequestParam("path") String filePath,
            HttpServletResponse response) {
        File file = new File(resolveUploadPath(), filePath);

        if (!file.exists() || !file.isFile()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // 设置响应头
        response.setContentType(getContentType(file.getName()));
        response.setContentLengthLong(file.length());
        response.setHeader(
                "Content-Disposition",
                "inline; filename=" + URLEncoder.encode(file.getName(), StandardCharsets.UTF_8)
        );

        try (InputStream in = new FileInputStream(file);
             OutputStream out = response.getOutputStream()) {

            StreamUtils.copy(in, out);
            out.flush();

        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 解析上传根路径
     */
    private String resolveUploadPath() {
        String path = fileUploadConfig.getPath();

        // 相对路径 → 绝对路径
        if (!path.startsWith(File.separator) && !path.contains(":")) {
            path = System.getProperty("user.dir") + File.separator + path;
        }

        if (!path.endsWith(File.separator)) {
            path += File.separator;
        }
        return path;
    }

    /**
     * 根据文件后缀返回 Content-Type
     */
    private String getContentType(String filename) {
        String lower = filename.toLowerCase();
        if (lower.endsWith(".png")) {
            return "image/png";
        }
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
            return "image/jpeg";
        }
        if (lower.endsWith(".gif")) {
            return "image/gif";
        }
        if (lower.endsWith(".pdf")) {
            return "application/pdf";
        }
        return "application/octet-stream";
    }
}