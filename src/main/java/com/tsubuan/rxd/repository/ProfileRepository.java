package com.tsubuan.rxd.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.tsubuan.rxd.model.Profile;

public interface ProfileRepository extends JpaRepository<Profile, String> {
  @Query("SELECT json_extract(json, '$.avatarUrl') FROM Profile WHERE id=:id")
  Optional<String> findAvatarUrlById(String id);

  @Query("SELECT json_extract(json, '$.profileUrls[0]') FROM Profile WHERE id=:id")
  Optional<String> findProfileUrlsById(String id);
}
