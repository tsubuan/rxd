package com.tsubuan.rxd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.tsubuan.rxd.model.Channel;
import java.util.Optional;


public interface ChannelRepository extends JpaRepository<Channel, Long> {
  @Query("SELECT c FROM Channel c WHERE c.code = ?1")
  Optional<Channel> findByCode(String code);
}
