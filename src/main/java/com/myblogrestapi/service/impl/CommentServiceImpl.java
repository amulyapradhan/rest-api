package com.myblogrestapi.service.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.myblogrestapi.Exception.ResourceNotFoundException;
import com.myblogrestapi.Repository.CommentRepository;
import com.myblogrestapi.Repository.PostRepository;
import com.myblogrestapi.entity.Comment;
import com.myblogrestapi.entity.Post;
import com.myblogrestapi.payLoad.CommentDto;

@Service
public class CommentServiceImpl implements CommentService {

	private CommentRepository commentRepository;
	private PostRepository postRepository;
	private ModelMapper mapper;
	
	public CommentServiceImpl(CommentRepository commentRepository,
			PostRepository postRepository, ModelMapper mapper) {
			this.commentRepository = commentRepository;
			this.postRepository = postRepository;
			this.mapper = mapper;
			}
	@Override
	public CommentDto createComment(long postId, CommentDto commentDto) {
		Comment comment = mapToEntity(commentDto);
		// retrieve post entity by id
		Post post = postRepository.findById(postId).orElseThrow(
		() -> new ResourceNotFoundException("Post", "id", postId));
		// set post to comment entity
		comment.setPost(post);
		// comment entity to DB
		Comment newComment = commentRepository.save(comment);
		return mapToDTO(newComment);
	
	}
	private CommentDto mapToDTO(Comment comment) {
		CommentDto commentDto = mapper.map(comment, CommentDto.class);
		CommentDto commentDto1 = new CommentDto();
		commentDto1.setId(comment.getId());
		commentDto1.setName(comment.getName());
		commentDto1.setEmail(comment.getEmail());
		commentDto1.setBody(comment.getBody());
		return commentDto1;
	}
	private Comment mapToEntity(CommentDto commentDto) {
		Comment comment = mapper.map(commentDto, Comment.class);
		Comment comment1 = new Comment();
		comment1.setId(commentDto.getId());
		comment1.setName(commentDto.getName());
		comment1.setEmail(commentDto.getEmail());
		comment1.setBody(commentDto.getBody());
		return comment1;
		}
}
