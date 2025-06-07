package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.form.ChannelForm;
import com.tsubuan.rxd.model.Channel;
import com.tsubuan.rxd.repository.ChannelRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class ChannelController {
  private final ChannelRepository channelRepository;

  @GetMapping("/channel")
  public List<Channel> getAll() {
      return channelRepository.findAll();
  }

  @PostMapping("/channel")
  public @ResponseBody Channel newChannel(@RequestBody @Valid ChannelForm form) {
      Channel channel = new Channel();
      channel.setCode(form.getCode());
      channel.setTitle(form.getTitle());
      channel.setLink(form.getLink());
      channel.setDescription(form.getDescription());
      return channelRepository.save(channel);
  }
}
