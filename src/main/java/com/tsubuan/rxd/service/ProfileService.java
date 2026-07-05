package com.tsubuan.rxd.service;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tsubuan.rxd.exception.NotFoundException;
import com.tsubuan.rxd.model.Artist;
import com.tsubuan.rxd.model.Profile;
import com.tsubuan.rxd.model.ProfileDetail;
import com.tsubuan.rxd.model.ProfileJson;
import com.tsubuan.rxd.repository.ArtistRepository;
import com.tsubuan.rxd.repository.ProfileRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileService {
  private static final String BASE_URL = "https://helloproject.com/";

  private static final List<String> OG_URLS = List.of(
    "https://www.jp-r.co.jp/",
    "https://up-front-create.com/"
  );

  private final ArtistRepository artistRepository;
  private final ProfileRepository profileRepository;

  public String getProfile(Long id) {
    Artist artist = artistRepository.findById(id).orElseThrow(() -> new NotFoundException("No such artist exists: " + id));
    String artistCode = artist.getCode();
    if (artistCode != null) {
      String json = profileRepository.findById(artistCode).map(Profile::getJson).orElse(null);
      if (json != null) {
        return json;
      }
    }
    return supplementaryProfile(artist);
  }

  public ProfileJson updateProfile(Long id) {
    Artist artist = artistRepository.findById(id).orElseThrow(() -> new NotFoundException("No such artist eists: " + id));
    return updateProfile(artist.getUnitCode(), artist.getCode());
  }

  private ProfileJson updateProfile(String unit, String id) {
    ProfileJson json;
    try {
      json = getProfile(unit, id);
      String jsonString = serializeProfileJson(json);
      if (jsonString != null) {
        Profile profile = new Profile();
        profile.setId(id);
        profile.setJson(jsonString);
        profileRepository.save(profile);
        return json;
      }
    } catch (IOException e) {
      log.error("Failed to update profile for {}: {}", id, e.getMessage());
      throw new NotFoundException("Failed to serialize profile for id: " + id, e);
    }
    return json;
  }
  
  public ProfileJson getProfile(String unit, String id) throws IOException {
    Document document = getProfileDocument(unit, id);
    if (document == null) {
      throw new IOException("Failed to get profile document: " + unit + ", " + id);
    }
    ProfileJson json = new ProfileJson();
    json.setId(id);
    json.setUnit(unit);
    json.setUrl(document.baseUri());
    json.setNameJa(document.selectFirst("div.MemberHeader__content div h1").text());
    document.selectStream("div.MemberHeader__content div div").map(Element::text).findFirst().ifPresent(t -> {
      String[] names = t.split("\\s*／\\s*");
      if (names.length > 0) {
        json.setNameEn(names[0]);
      }
      if (names.length > 1) {
        json.setNameReading(names[1]);
      }
    });
    String avatarQuery = String.format("a[href=\"/%s/%s/\"] div.MemberPanel__image div img.object-cover", unit, id);
    json.setAvatarUrl(document.selectStream(avatarQuery).findFirst().map(e -> e.attr("abs:src")).orElse(null));
    json.setProfileUrls(document.select("div.Carousel--member div.swiper-slide img.object-cover").eachAttr("abs:src"));
    json.setDetails(document.selectStream("div.MemberHeader__details dl.MemberHeader__detail")
      .map(e -> new ProfileDetail(e.selectFirst("dt").text(), e.selectFirst("dd").text()))
      .toList());
    json.setColorCode(document.selectStream("dd.MemberHeader__color")
      .map(e -> e.attr("style"))
      .filter(s -> s.contains("background-color:"))
      .map(s -> s.replace("background-color:", "").trim())
      .filter(Predicate.not(String::isEmpty))
      .findFirst()
      .orElse(null));
    return json;
  }

  private Document getProfileDocument(String unit, String id) {
    String helloUrl = BASE_URL + unit + "/" + id + "/";
    try {
      return Jsoup.connect(helloUrl).get();
    } catch (IOException e) {
      log.error("Failed to get document: " + helloUrl);
      for (String url : OG_URLS) {
        String ogUrl = url + id + "/";
        try {
          return Jsoup.connect(ogUrl).get();
        } catch (IOException eo) {
          log.error("Failed to get document: " + ogUrl);
          // ignore it.
        }
      }
    }
    return null;
  }

  private String serializeProfileJson(ProfileJson json) throws JsonProcessingException {
    ObjectMapper mapper = new ObjectMapper();
    return mapper.writeValueAsString(json);
  }

  private String supplementaryProfile(Artist artist) {
    ProfileJson json = new ProfileJson();
    json.setId(artist.getCode() != null ? artist.getCode() : artist.getId().toString());
    json.setNameJa(artist.getName());
    json.setUnit(artist.getUnitCode());
    json.setProfileUrls(Collections.emptyList());
    json.setDetails(Collections.emptyList());
    try {
      return serializeProfileJson(json);
    } catch (JsonProcessingException e) {
      log.error("Failed to serialize JSON", e);
    }
    return "{}";
  }
}
