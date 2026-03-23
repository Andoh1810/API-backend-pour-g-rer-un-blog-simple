package com.example.gestion_blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion_blog.model.blog;

public interface blogRepository extends JpaRepository<blog, Integer>{
    
}
