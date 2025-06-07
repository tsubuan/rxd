package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.model.Artist;
import com.tsubuan.rxd.repository.ArtistRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class ArtistController {
  private final ArtistRepository artistRepository;

  @GetMapping("/artist")
  public List<Artist> getAll() {
      return artistRepository.findAll();
  }
  
  @GetMapping("/artist/{id}")
  public Artist getByID(@PathVariable Long id) {
      return artistRepository.findById(id).orElseThrow();
  }

  @PostMapping("/artist")
  public @ResponseBody Artist newArtist(@RequestBody @Valid Artist newArtist) {
    return artistRepository.save(newArtist);
  }

  @GetMapping("/artist/checked")
  public List<Artist> getChecked() {
    return artistRepository.findByChecked(true);
  }
}
