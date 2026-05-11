package com.tekup.sdia_s_rev.repository;

import com.tekup.sdia_s_rev.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserProfileRepository  extends JpaRepository<UserProfile , Long> {

    List<UserProfile> findByFullname(String fullname);
}
