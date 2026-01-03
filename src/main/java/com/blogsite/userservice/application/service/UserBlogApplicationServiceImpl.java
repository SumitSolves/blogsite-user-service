package com.blogsite.userservice.application.service;

import com.blogsite.userservice.application.dto.UserBlogResponse;
import com.blogsite.userservice.domain.repository.UserRepository;
import com.blogsite.userservice.infrastructure.client.BlogServiceClient;
import com.blogsite.userservice.interfaces.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserBlogApplicationServiceImpl implements UserBlogApplicationService{

    private final BlogServiceClient blogServiceClient;
    private final UserRepository userRepository;

    public UserBlogApplicationServiceImpl(BlogServiceClient blogServiceClient, UserRepository userRepository) {
        this.userRepository = userRepository;
        this.blogServiceClient = blogServiceClient;
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserBlogResponse> getAllBlogsOfUser(Long userId) {

        userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        return blogServiceClient.getBlogsByAuthor(userId);
    }
}
