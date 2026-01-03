package com.blogsite.userservice.application.service;

import com.blogsite.userservice.application.dto.UserBlogResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


public interface UserBlogApplicationService {

    @Transactional(readOnly = true)
    List<UserBlogResponse> getAllBlogsOfUser(Long userId);
}
