package com.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

/**
 * 用户资料更新请求DTO
 *
 * @author blog
 * @since 2024-05-04
 */
@Builder
@Data
@Schema(description = "用户资料更新请求DTO")
public class UserUpdateDTO {

    @Schema(description = "昵称", example = "测试用户")
    @Size(max = 20, message = "昵称长度不能超过20个字符")
    private String nickname;

    @Schema(description = "头像URL", example = "https://example.com/avatar.jpg")
    @Size(max = 255, message = "头像URL长度不能超过255个字符")
    private String avatar;

    @Schema(description = "简介", example = "这是一个测试用户")
    @Size(max = 500, message = "简介长度不能超过500个字符")
    private String bio;

    @Schema(description = "网站", example = "https://example.com")
    @Size(max = 255, message = "网站URL长度不能超过255个字符")
    private String website;
}