package com.social.media.respositories;

import com.social.media.Models.Post;
import com.social.media.Models.SocialUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRespository extends JpaRepository<Post, Long> {
}
