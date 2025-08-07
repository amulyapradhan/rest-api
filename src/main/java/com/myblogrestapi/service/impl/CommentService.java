package com.myblogrestapi.service.impl;

import com.myblogrestapi.payLoad.CommentDto;

public interface CommentService {
	CommentDto createComment(long postId, CommentDto commentDto);
}
