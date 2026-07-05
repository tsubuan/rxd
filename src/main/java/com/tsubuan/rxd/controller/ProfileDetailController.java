package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.model.ProfileJson;
import com.tsubuan.rxd.service.ProfileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class ProfileDetailController {
  private final ProfileService profileService;

  @GetMapping("/profile/{id}")
  public String getProfile(@PathVariable Long id) {
    return profileService.getProfile(id);
  }

  @GetMapping("/profile/{id}/update")
  public ProfileJson updateProfile(@PathVariable Long id) {
    return profileService.updateProfile(id);
  }
}
