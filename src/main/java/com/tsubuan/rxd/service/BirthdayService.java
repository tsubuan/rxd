package com.tsubuan.rxd.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.LongStream;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import com.tsubuan.rxd.model.Artist;
import com.tsubuan.rxd.repository.ArtistRepository;

import lombok.RequiredArgsConstructor;
import net.fortuna.ical4j.model.Calendar;
import net.fortuna.ical4j.model.component.VEvent;
import net.fortuna.ical4j.model.property.Description;
import net.fortuna.ical4j.model.property.ProdId;
import net.fortuna.ical4j.model.property.immutable.ImmutableCalScale;
import net.fortuna.ical4j.model.property.immutable.ImmutableVersion;
import net.fortuna.ical4j.model.property.Uid;

@Service
@RequiredArgsConstructor
public class BirthdayService {
  private static final long BIRTHDAY_MAX_YEAR = 2036;

  private final ArtistRepository artistRepository;

  public String getVCalendar() {
    List<Artist> artists = getArtistsWithBirthday();
    Calendar calendar = new Calendar();
    calendar.add(new ProdId("-//tsubuan.com//RxBD 1.0//EN"));
    calendar.add(ImmutableVersion.VERSION_2_0);
    calendar.add(ImmutableCalScale.GREGORIAN);
    calendar.add(new Description("誕生日のカレンダー"));
    artists.stream().flatMap(this::createEvents).forEach(calendar::add);
    return calendar.toString();
  }

  private Stream<VEvent> createEvents(Artist artist) {
    long maxAge = BIRTHDAY_MAX_YEAR - artist.getBirthday().getYear();
    return LongStream.rangeClosed(0L, maxAge)
      .mapToObj(age -> createBirthdayEvent(artist, age))
      ;
  }

  private VEvent createBirthdayEvent(Artist artist, long age) {
    LocalDate birthday = artist.getBirthday();
    LocalDate eventDate = birthday.plusYears(age);
    String description = String.format("%sさんの%d歳の誕生日", artist.getName(), age);
    VEvent event = new VEvent(eventDate, eventDate.plusDays(1L), description);
    String uid = String.format("BD_%04d_%s_%s_%02d", artist.getId(), artist.getCode(), artist.getBirthday().format(DateTimeFormatter.BASIC_ISO_DATE), age);
    event.add(new Uid(uid));
    return event;
  }

  private List<Artist> getArtistsWithBirthday() {
    return artistRepository.findByBirthdayIsNotNull();
  }
}
