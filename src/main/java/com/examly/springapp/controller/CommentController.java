package com.examly.springapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    @DeleteMapping("{id}")
  public ResponseEntity<String> deleteComment(@PathVariable Long id){
  return ResponseEntity.ok("Comment is deleted");  
    
}
}