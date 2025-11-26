package com.tsubuan.rxd.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.tsubuan.rxd.exception.NotFoundException;
import com.tsubuan.rxd.form.UnitForm;
import com.tsubuan.rxd.model.Unit;
import com.tsubuan.rxd.repository.UnitRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UnitService {
  private final UnitRepository unitRepository;

  public List<Unit> findAll() {
    return unitRepository.findAll(
      Sort.by(Sort.Direction.ASC, "sortOrder")
      .and(Sort.by(Sort.Direction.ASC, "id"))
    );
  }

  public Unit getOne(@NonNull Long id) {
    return unitRepository.findById(id).orElseThrow(() -> new NotFoundException("Unit not exists: " + id));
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
  public Unit update(UnitForm form, @NonNull Long id) {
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
  public void delete(@NonNull Long id) {
    unitRepository.deleteById(id);
  }
}
