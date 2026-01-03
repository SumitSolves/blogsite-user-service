package com.blogsite.userservice.interfaces.controller;

import com.blogsite.userservice.application.dto.UserBlogResponse;
import com.blogsite.userservice.application.service.UserBlogApplicationService;
import jakarta.websocket.server.PathParam;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1.0/blogsite/user")
public class UserBlogController {

    private final UserBlogApplicationService userBlogApplicationService;

    public UserBlogController(
            UserBlogApplicationService userBlogApplicationService) {
        this.userBlogApplicationService = userBlogApplicationService;
    }

    @GetMapping("/getall/blogs/{userId}")
    public ResponseEntity<List<UserBlogResponse>> getAllBlogs(@PathVariable String userId) {
        //Long currentUserId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(userBlogApplicationService.getAllBlogsOfUser(Long.valueOf(userId)));
    }

    // add / update / delete will go here later
}
