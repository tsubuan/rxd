package com.tsubuan.rxd.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.tsubuan.rxd.exception.NotFoundException;
import com.tsubuan.rxd.form.UnitForm;
import com.tsubuan.rxd.model.Artist;
import com.tsubuan.rxd.model.Unit;
import com.tsubuan.rxd.repository.UnitRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UnitService {
  private final UnitRepository unitRepository;

  private final MediaService mediaService;

  private final ArtistService artistService;

  private static final String AVATAR_IMAGE_DIR = "avatar";

  public List<Unit> findAll() {
    return unitRepository.findAll(
      Sort.by(Sort.Direction.ASC, Unit::getSortOrder)
      .and(Sort.by(Sort.Direction.ASC, Unit::getId))
    ).stream().map(this::attachAvatarUrl).toList();
  }

  public Unit getOne(Long id) {
    return unitRepository.findById(id)
      .map(this::attachAvatarUrl)
      .orElseThrow(() -> new NotFoundException("Unit not exists: " + id));
  }

  public Unit getByCode(String code) {
    return unitRepository.findByCode(code)
      .map(this::attachAvatarUrl)
      .map(this::sortArtists)
      .orElseThrow(() -> new NotFoundException("Unit not exists: " + code));
  }

  public List<Unit> getCheckedUnits() {
    return unitRepository.findByChecked(true);
  }

  @Transactional
  public Unit newUnit(UnitForm form) {
    Unit unit = new Unit();
    unit.setCode(form.getCode());
    unit.setName(form.getName());
    unit.setChecked(form.isChecked());
    unit.setSortOrder(form.getSortOrder());
    return unitRepository.save(unit);
  }

  @Transactional
  public Unit update(UnitForm form, Long id) {
    return unitRepository.findById(id)
      .map(unit -> {
        unit.setCode(form.getCode());
        unit.setName(form.getName());
        unit.setChecked(form.isChecked());
        unit.setSortOrder(form.getSortOrder());
        return unitRepository.save(unit);
      })
      .orElseThrow(() -> new NotFoundException("Not Units exists: " + id));
  }

  @Transactional
  public void delete(Long id) {
    unitRepository.deleteById(id);
  }

  private Unit attachAvatarUrl(Unit unit) {
    if (unit.getAvatarUrl() == null) {
      mediaService.getImageUrl(unit.getCode(), AVATAR_IMAGE_DIR).ifPresent(unit::setAvatarUrl);
    }
    unit.getArtists().forEach(artistService::attachProfileUrl);
    return unit;
  }

  private Unit sortArtists(Unit unit) {
    unit.getArtists().sort(Comparator.comparing(Artist::getSortOrder));
    return unit;
  }
}
