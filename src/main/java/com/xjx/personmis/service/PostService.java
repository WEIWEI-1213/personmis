package com.xjx.personmis.service;

import com.xjx.personmis.entity.Depart;
import com.xjx.personmis.entity.DepartByCon;
import com.xjx.personmis.entity.Post;
import com.xjx.personmis.entity.PostByCon;

import java.util.List;
import java.util.Map;

public interface PostService {
    String addPost(Post post);
    Map<String, Object> selectPostByPage(PostByCon postByCon);
    Map<String, Object> selectPostByCon(PostByCon postByCon);
    Post getPostDetail(int id);
    String updatePost(Post post);
    List<Post> getPost();
    String deletePost(int id);
}
