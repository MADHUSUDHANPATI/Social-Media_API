package com.social.media.respositories;

import com.social.media.Models.SocialUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialUserRespository extends JpaRepository<SocialUser, Long> {
}
