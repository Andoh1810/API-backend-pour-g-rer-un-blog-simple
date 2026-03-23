package com.example.gestion_blog.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.gestion_blog.model.blog;
import com.example.gestion_blog.repository.blogRepository;

@Service
public class blogServices {
 
    @Autowired
    private blogRepository blogRepository;

    public List<blog> getAll(){
        return blogRepository.findAll();
    } 

    public blog getById(int id){
        return blogRepository.findById(id).orElse(null);
    }

    public blog createBlog(blog b){
        b.setCreatedAt(LocalDateTime.now());
        return blogRepository.save(b);
    }

    public blog updateBlog(int id, blog b){
        return blogRepository.save(b);
    }

    public void deleteBlog(int id){
        blogRepository.deleteById(id);
    }

}
