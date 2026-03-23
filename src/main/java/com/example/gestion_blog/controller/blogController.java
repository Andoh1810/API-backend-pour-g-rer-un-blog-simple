package com.example.gestion_blog.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gestion_blog.model.blog;
import com.example.gestion_blog.service.blogServices;

@RestController
@RequestMapping("/api/articles")
public class blogController {
    
    @Autowired
    private blogServices blogServices;

    @GetMapping()
    public List<blog> getBlogs(){

        return blogServices.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<blog> getBlogById(@PathVariable int id){

        blog b =  blogServices.getById(id);
        if(b!=null){
            return ResponseEntity.ok(b);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping()
    public blog creerBlog(@RequestBody blog b){
        return blogServices.createBlog(b);
    }

    @PutMapping("/{id}")
    public blog uptdate(@PathVariable int id, @RequestBody blog b){
        return blogServices.updateBlog(id, b);
    }

    @DeleteMapping("/{id}")
    public void deleteBlog(@PathVariable int id){
        blogServices.deleteBlog(id);
    }


}

