package me.jspark.springdev.controller;


import lombok.RequiredArgsConstructor;
import me.jspark.springdev.dao.Article;
import me.jspark.springdev.dto.ArticleViewResponse;
import me.jspark.springdev.service.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class BlogViewController {
    private final BlogService blogService;
//    public BlogViewController(BlogService blogService){
//        this.blogService = blogService;
//    }
    @GetMapping("/articles")
    public String getArticles(Model model){
        List<Article> articles = blogService.findAll();
        List<ArticleViewResponse> result =  articles.stream().map(ArticleViewResponse::new).toList();
        model.addAttribute("articles", result);
        return "articlesList";
    }

    @GetMapping("/articles/{id}")
    public String getArticle(Model model, @PathVariable Long id){
        Article article = blogService.findById(id);
        ArticleViewResponse result = new ArticleViewResponse(article);
        model.addAttribute("article", result);
        return "articleView";
    }

    @GetMapping("/new-article")
    public String newArticle(Long id, Model model){
        // 새로운 블로그 글 등록 페이지 요청
        if (id == null){
            model.addAttribute("article", new ArticleViewResponse());
            // 기존 글 수정 페이지 요청
        }else {
            Article article = blogService.findById(id);
            model.addAttribute("article", new ArticleViewResponse(article));
        }
        return "newArticle";
    }

}
