package com.myblogrestapi.service.impl;

import java.util.List;

import com.myblogrestapi.payLoad.PostDto;
import com.myblogrestapi.payLoad.PostResponse;

public interface PostService {
PostDto createPost(PostDto postDto);
PostResponse getAllPosts(int pageNo, int pageSize, String sortBy, String sortDir);
PostDto getPostById(long id);
PostDto updatePost(PostDto postDto, long id);
void deletePostById(long id);

}
