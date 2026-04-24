package com.social.media.respositories;

import com.social.media.Models.SocialProfile;
import com.social.media.Models.SocialUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialProfileRespository extends JpaRepository<SocialProfile, Long> {
}
