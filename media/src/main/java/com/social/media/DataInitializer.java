package com.social.media;

import com.social.media.Models.Post;
import com.social.media.Models.SocialGroup;
import com.social.media.Models.SocialProfile;
import com.social.media.Models.SocialUser;
import com.social.media.respositories.PostRespository;
import com.social.media.respositories.SocialGroupRespository;
import com.social.media.respositories.SocialProfileRespository;
import com.social.media.respositories.SocialUserRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//
//Main purpose:
//
//        ✅ 1. Insert dummy/test data into database
//✅ 2. Test entity relationships (OneToMany, ManyToMany, etc.)
//✅ 3. Verify fetch types (LAZY / EAGER)
//✅ 4. Avoid manually inserting data every time

@Configuration
public class DataInitializer {

    private final SocialUserRespository socialUserRespository;
    private final SocialGroupRespository socialGroupRespository;
    private final SocialProfileRespository socialProfileRespository;
    private final PostRespository postRespository;

    public DataInitializer(SocialUserRespository socialUserRespository, SocialGroupRespository socialGroupRespository, SocialProfileRespository socialProfileRespository, PostRespository postRespository) {
        this.socialUserRespository = socialUserRespository;
        this.socialGroupRespository = socialGroupRespository;
        this.socialProfileRespository = socialProfileRespository;
        this.postRespository = postRespository;
    }

    @Bean
    public CommandLineRunner initializeData() {      //CommandLineRunner runs automatically when Spring Boot starts

        return args -> {

            //Create some users
            SocialUser user1= new SocialUser();
            SocialUser user2= new SocialUser();
            SocialUser user3= new SocialUser();

            // Save the users to the Database

            socialUserRespository.save(user1);
            socialUserRespository.save(user2);
            socialUserRespository.save(user3);

            //Create some groups
            SocialGroup group1= new SocialGroup();
            SocialGroup group2= new SocialGroup();

            //Add users to the group
            group1.getSocialUsers().add(user1);
            group1.getSocialUsers().add(user2);

            group2.getSocialUsers().add(user2);
            group2.getSocialUsers().add(user3);

            socialGroupRespository.save(group1);
            socialGroupRespository.save(group2);

            //Associate users with group

            user1.getSocialGroups().add(group1);
            user2.getSocialGroups().add(group1);

            user2.getSocialGroups().add(group2);
            user3.getSocialGroups().add(group2);

            socialUserRespository.save(user1);
            socialUserRespository.save(user2);
            socialUserRespository.save(user3);

            //Save the groups


            //Create some posts

            Post post1= new Post();
            Post post2= new Post();
            Post post3= new Post();

            //Associate posts with user

            post1.setSocialUser(user1);
            post2.setSocialUser(user2);
            post3.setSocialUser(user3);

            //Save the posts

            postRespository.save(post1);
            postRespository.save(post2);
            postRespository.save(post3);

            SocialProfile socialProfile1= new SocialProfile();
            SocialProfile socialProfile2= new SocialProfile();
            SocialProfile socialProfile3= new SocialProfile();

            socialProfile1.setUser(user1);
            socialProfile2.setUser(user2);
            socialProfile3.setUser(user3);


            socialProfileRespository.save(socialProfile1);
            socialProfileRespository.save(socialProfile2);
            socialProfileRespository.save(socialProfile3);

            System.out.println("Fetch types");
            socialUserRespository.findById(1L);
        };



    }
}
