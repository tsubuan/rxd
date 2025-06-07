package com.tsubuan.rxd.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.form.TemplateForm;
import com.tsubuan.rxd.model.Template;
import com.tsubuan.rxd.service.TemplateService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class TemplateController {
  private final TemplateService templateService;

  @GetMapping("/template")
  public @ResponseBody List<Template> getAll() {
    return templateService.getAll();
  }

  @GetMapping("/template/{id}")
  public @ResponseBody Template getOne(@PathVariable Long id) {
    return templateService.getOne(id);
  }

  @PostMapping("/template")
  public Template newTemplate(@RequestBody @Valid TemplateForm form) {
    return templateService.save(form);
  }

  @PutMapping("/template/{id}")
  public Template updateTemplate(@RequestBody @Valid TemplateForm form, @PathVariable Long id) {
    return templateService.update(form, id);
  }

  @DeleteMapping("/template/{id}")
  public void deleteTemplate(@PathVariable Long id) {
    templateService.delete(id);
  }
}
