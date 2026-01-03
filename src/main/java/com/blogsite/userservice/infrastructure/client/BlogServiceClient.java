package com.blogsite.userservice.infrastructure.client;

import com.blogsite.userservice.application.dto.UserBlogResponse;
import com.blogsite.userservice.security.JwtContextUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
public class BlogServiceClient {

    private final WebClient webClient;
    private final String blogServiceBaseUrl;
    private final JwtContextUtil jwtContextUtil;

    public BlogServiceClient(
            WebClient webClient,
            JwtContextUtil jwtContextUtil,
            @Value("${blog.service.base-url}") String blogServiceBaseUrl) {

        this.webClient = webClient;
        this.jwtContextUtil = jwtContextUtil;
        this.blogServiceBaseUrl = blogServiceBaseUrl;
    }

    /* =========================
       GET BLOGS BY AUTHOR
       ========================= */
    public List<UserBlogResponse> getBlogsByAuthor(Long authorId) {

        return webClient.get()
                .uri(blogServiceBaseUrl + "/api/v1.0/blogsite/blogs/user/{authorId}",
                        authorId)
                .header("Authorization",
                        jwtContextUtil.getAuthorizationHeader())
                .retrieve()
                .bodyToFlux(UserBlogResponse.class)
                .collectList()
                .block();
    }
}
