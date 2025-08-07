package com.myblogrestapi.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myblogrestapi.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

}
