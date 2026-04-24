package com.social.media.service;

import com.social.media.Models.SocialUser;
import com.social.media.respositories.SocialUserRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialService {

    @Autowired
    private SocialUserRespository socialUserRespository;

    public List<SocialUser> getAllUsers() {
        return socialUserRespository.findAll();
    }

    public SocialUser createUser(SocialUser socialUser) {

        return socialUserRespository.save(socialUser);
    }

    public SocialUser deleteUser(Long userId) {

        SocialUser socialUser = socialUserRespository.findById(userId)
                .orElseThrow(()-> new RuntimeException("Data not found"));

        return socialUser;
    }
}
