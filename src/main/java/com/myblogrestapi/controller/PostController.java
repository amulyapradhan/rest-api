package com.myblogrestapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.myblogrestapi.payLoad.PostDto;
import com.myblogrestapi.payLoad.PostResponse;
import com.myblogrestapi.service.impl.PostService;

@RestController
@RequestMapping("/api/posts")
public class PostController {

	private PostService postService;
	public PostController(PostService postService) {
		this.postService=postService;
	}
	
	//Create BlogPost Rest API
	@PostMapping
	public ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto){
		return new ResponseEntity<>(postService.createPost(postDto),HttpStatus.CREATED);
		
	}
	
	// Get All Post Rest API
	@GetMapping
	public PostResponse getAllPosts(
			@RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
			@RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
			@RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
			@RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
			){
			return postService.getAllPosts(pageNo, pageSize, sortBy, sortDir);
			}
	
	// get post by id
	@GetMapping("/{id}")
	public ResponseEntity<PostDto> getPostById(@PathVariable(name = "id") long id){
	return ResponseEntity.ok(postService.getPostById(id));
	}
	
	// update post by id rest API
	@PutMapping("/{id}")
	public ResponseEntity<PostDto> updatePost(@RequestBody PostDto postDto, 
			@PathVariable(name = "id") long id){
	PostDto postResponse = postService.updatePost(postDto, id);
	return new ResponseEntity<>(postResponse, HttpStatus.OK);
	}
	
	 // delete post rest API By ID
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deletePost(@PathVariable(name = "id") long id){
		postService.deletePostById(id);
		return new ResponseEntity<>("Post entity deleted successfully.", HttpStatus.OK);
		
	}
}
