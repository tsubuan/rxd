package com.tsubuan.rxd.service;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.tsubuan.rxd.model.Artist;
import com.tsubuan.rxd.repository.ArtistRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ArtistService {
  private final ArtistRepository artistRepository;

  @Cacheable("artists")
  public List<Artist> getAll() {
    return artistRepository.findAll();
  }

  public List<String> getCheckedArtists() {
    return artistRepository.findByChecked(true).stream().map(Artist::getName).toList();
  }
}
