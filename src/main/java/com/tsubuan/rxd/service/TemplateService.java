package com.tsubuan.rxd.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.tsubuan.rxd.exception.DuplicateCodeException;
import com.tsubuan.rxd.exception.NotFoundException;
import com.tsubuan.rxd.form.TemplateForm;
import com.tsubuan.rxd.model.Template;
import com.tsubuan.rxd.repository.TemplateRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TemplateService {
  private final TemplateRepository templateRepository;
  private final StationService stationService;

  public List<Template> getAll() {
    return templateRepository.findAll(Sort.by(Sort.Direction.ASC, "code"));
  }

  public Template getOne(@NonNull Long id) {
    return templateRepository.findById(id).orElseThrow();
  }

  @Transactional
  public Template save(@NonNull TemplateForm form) {
    var template = toTemplate(form);
    if (template != null) {
      return templateRepository.save(template);
    }
    return null;
  }

  @Transactional
  public Template update(TemplateForm form, @NonNull Long id) {
    return templateRepository.findById(id)
      .map(template -> {
        var byCode = templateRepository.findByCode(form.getCode());
        if (!byCode.isEmpty() && !byCode.get(0).getId().equals(id)) {
          throw new DuplicateCodeException("Template code already exists: " + form.getCode());
        }
        template.setCode(form.getCode());
        template.setTitle(form.getTitle());
        template.setTitlePattern(form.getTitlePattern());
        template.setArtists(form.getArtists());
        template.setArtwork(form.getArtwork());
        template.setStartTime(form.getStartTime());
        template.setDayOfWeek(form.getDayOfWeek());
        template.setAutoImport(form.isAutoImport());
        template.setStation(stationService.getByCode(form.getStationCode()));
        return templateRepository.save(template);
      })
      .orElseThrow(() -> new NotFoundException("No Templates exists: " + id));
  }

  @Transactional
  public void delete(@NonNull Long id) {
    templateRepository.deleteById(id);
  }

  public List<Template> getAutoImportable() {
    return templateRepository.findByAutoImport(true);
  }

  private Template toTemplate(final TemplateForm form) {
    var template = new Template();
    template.setId(form.getId());
    template.setCode(form.getCode());
    template.setTitle(form.getTitle());
    template.setTitlePattern(form.getTitlePattern());
    template.setArtists(form.getArtists());
    template.setArtwork(form.getArtwork());
    template.setStartTime(form.getStartTime());
    template.setDayOfWeek(form.getDayOfWeek());
    template.setAutoImport(form.isAutoImport());
    template.setStation(stationService.getByCode(form.getStationCode()));
    return template;
  }
}
