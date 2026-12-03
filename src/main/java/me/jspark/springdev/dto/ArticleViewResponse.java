package me.jspark.springdev.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import me.jspark.springdev.dao.Article;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class ArticleViewResponse {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    public ArticleViewResponse(Article article){
        this.id = article.getId();
        this.title = article.getTitle();
        this.content = article.getContent();
        this.createdAt = article.getCreateAt();
        this.updatedAt = article.getUpdateAt();
    }
}
