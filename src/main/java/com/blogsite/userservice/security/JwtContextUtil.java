package com.blogsite.userservice.security;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

@Component
public class JwtContextUtil {

    private final HttpServletRequest request;

    public JwtContextUtil(HttpServletRequest request) {
        this.request = request;
    }

    public String getAuthorizationHeader() {
        return request.getHeader("Authorization");
    }
}
