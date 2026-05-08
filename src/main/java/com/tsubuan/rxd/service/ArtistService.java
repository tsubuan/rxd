package com.tsubuan.rxd.service;

import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.tsubuan.rxd.exception.NotFoundException;
import com.tsubuan.rxd.form.ArtistForm;
import com.tsubuan.rxd.model.Artist;
import com.tsubuan.rxd.model.Unit;
import com.tsubuan.rxd.repository.ArtistRepository;
import com.tsubuan.rxd.repository.UnitRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ArtistService {
  private final ArtistRepository artistRepository;
  private final UnitRepository unitRepository;
  private final MediaService mediaService;

  private static final String AVATAR_IMAGE_DIR = "avatar";
  private static final String PROFILE_IMAGE_DIR = "profile/artist";

  private Pattern artistsPattern = null;

  public List<Artist> getAll() {
    return artistRepository.findAll(
      Sort.by(Sort.Direction.ASC, "unitId")
      .and(Sort.by(Sort.Direction.ASC, "sortOrder"))
      .and(Sort.by(Sort.Direction.ASC, "id"))
      ).stream().map(this::attachProfileUrl).toList();
  }

  public Artist getById(Long id) {
    return artistRepository.findById(id)
      .map(this::attachProfileUrl)
      .orElseThrow(() -> new NotFoundException("No Artists exists: " + id));
  }

  public List<String> getCheckedArtists() {
    return artistRepository.findByChecked(true).stream().map(Artist::getName).toList();
  }

  @Transactional
  public Artist save(ArtistForm form) {
    Artist artist = new Artist();
    artist.setCode(form.getCode());
    artist.setName(form.getName());
    artist.setUnit(unitRepository.findByCode(form.getUnitCode()).orElse(null));
    artist.setBirthday(form.getBirthday());
    artist.setNeedFix(form.isNeedFix());
    artist.setChecked(form.isChecked());
    artist.setSortOrder(form.getSortOrder());
    Artist saved = artistRepository.save(artist);
    resetPattern();
    return saved;
  }

  @Transactional
  public Artist update(ArtistForm form, Long id) {
    return artistRepository.findById(id)
      .map(artist -> {
        artist.setCode(form.getCode());
        artist.setName(form.getName());
        artist.setUnit(unitRepository.findByCode(form.getUnitCode()).orElse(null));
        artist.setBirthday(form.getBirthday());
        artist.setNeedFix(form.isNeedFix());
        artist.setChecked(form.isChecked());
        artist.setSortOrder(form.getSortOrder());
        Artist updated = artistRepository.save(artist);
        resetPattern();
        return updated;
      })
      .orElseThrow(() -> new NotFoundException("No Artists exists: " + id));
  }

  @Transactional
  public void delete(Long id) {
    artistRepository.deleteById(id);
    resetPattern();
  }

  public Pattern getArtistsPattern() {
    if (artistsPattern == null) {
      String artistsRegex = getAll().stream()
          .filter(Artist::isChecked)
          .map(this::defixedPattern)
          .collect(Collectors.joining("|"));
      String unitRegex = unitRepository.findByChecked(true).stream().map(Unit::getName).collect(Collectors.joining("|"));
      artistsPattern = Pattern.compile(String.join("|", artistsRegex, unitRegex));
    }
    return artistsPattern;
  }

  public List<String> getFeaturedArtists(String performers) {
    if (performers != null) {
      var featuredArtists = getAll().stream()
        .filter(artist -> isFeatured(artist, performers))
        .toList();
      var featuredUnits = unitRepository.findAll().stream()
        .filter(unit -> performers.contains(unit.getName()))
        .filter(unit -> !featuredArtists.stream().map(Artist::getUnit).anyMatch(u -> unit.getId().equals(u.getId())))
        .map(Unit::getName)
        .toList();
      return Stream.concat(featuredArtists.stream().map(Artist::getName), featuredUnits.stream()).toList();
    }
    return Collections.emptyList();
  }

  private String defixedPattern(Artist artist) {
    if (artist.isNeedFix()) {
      return artist.getName().replace("﨑", "(﨑|崎)");
    }
    return artist.getName();
  }

  private boolean isFeatured(Artist artist, String description) {
    return description.contains(artist.getName())
      || (artist.isNeedFix() && description.contains(artist.getName().replace("﨑", "崎")));
  }

  private void resetPattern() {
    artistsPattern = null;
  }

  public Artist attachProfileUrl(Artist artist) {
    if (artist.getAvatarUrl() == null) {
      mediaService.getImageUrl(artist.getCode(), AVATAR_IMAGE_DIR).ifPresent(artist::setAvatarUrl);
    }
    if (artist.getProfileUrl() == null) {
      mediaService.getImageUrl(artist.getCode(), PROFILE_IMAGE_DIR).ifPresent(artist::setProfileUrl);
    }
    return artist;
  }
}
