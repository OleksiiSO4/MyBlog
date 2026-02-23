package com.myWebSite.Blog.repo;

import com.myWebSite.Blog.modeles.Post;
import org.springframework.data.repository.CrudRepository;

public interface PostRepository extends CrudRepository<Post, Long> {

}
