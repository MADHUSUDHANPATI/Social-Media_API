package com.social.media.respositories;

import com.social.media.Models.SocialGroup;
import com.social.media.Models.SocialUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialGroupRespository extends JpaRepository<SocialGroup, Long> {
}
