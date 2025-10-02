package com.example.demo.Components;



import java.io.IOException;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.Service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtUtil;
    
    @Override 
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException{
        String authPart = request.getHeader(HttpHeaders.AUTHORIZATION); 
        if(authPart == null || authPart == "" || !authPart.startsWith("Bearer ")){
            System.out.println("No token found");
           filterChain.doFilter(request, response);
           return;
        }
        String token = authPart.substring(7);
        if(!jwtUtil.validateToken(token)){
            System.out.println("Invalid token");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return; 
        } 
     
        String username = jwtUtil.getUsernameFromToken(token);

        Authentication auth = new UsernamePasswordAuthenticationToken(username, null, new ArrayList<>());

        SecurityContextHolder.getContext().setAuthentication(auth);
        filterChain.doFilter(request, response);
    }

    @Override 
    protected boolean shouldNotFilter(HttpServletRequest request){
        String path = request.getRequestURI();
        if(path.startsWith("/api/auth")) return true; 
        return false; 
    }

}
