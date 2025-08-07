package com.myblogrestapi.payLoad;

import java.util.List;

import lombok.Data;

@Data
public class PostResponse {
	private List<PostDto> content;
	private long pageNo;
	private long pageSize;
	private long totalElement;
	private long totalPages;
	private boolean last;	
}
