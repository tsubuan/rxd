package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.form.ArtistForm;
import com.tsubuan.rxd.model.Artist;
import com.tsubuan.rxd.service.ArtistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class ArtistController {
  private final ArtistService artistService;

  @GetMapping("/artist")
  public List<Artist> getAll() {
      return artistService.getAll();
  }
  
  @GetMapping("/artist/{id}")
  public Artist getByID(@PathVariable Long id) {
      return artistService.getById(id);
  }

  @PostMapping("/artist")
  public @ResponseBody Artist newArtist(@RequestBody @Valid ArtistForm form) {
    return artistService.save(form);
  }

  @PutMapping("/artist/{id}")
  public Artist update(@RequestBody @Valid ArtistForm form, @PathVariable Long id) {
    return artistService.update(form, id);
  }

  @DeleteMapping("/artist/{id}")
  public void delete(@PathVariable Long id) {
    artistService.delete(id);
  }

  @PutMapping("/artist/reorder/{unitCode}")
  public void reorderArtists(@PathVariable String unitCode, @RequestBody List<Long> ids) {
    artistService.reorderArtists(unitCode, ids);
  }
}
