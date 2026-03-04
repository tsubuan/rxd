package com.tsubuan.rxd.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tsubuan.rxd.model.Artist;
import com.tsubuan.rxd.repository.ArtistRepository;

import lombok.RequiredArgsConstructor;
import net.fortuna.ical4j.model.Calendar;
import net.fortuna.ical4j.model.Recur;
import net.fortuna.ical4j.model.component.VEvent;
import net.fortuna.ical4j.model.property.Description;
import net.fortuna.ical4j.model.property.ProdId;
import net.fortuna.ical4j.model.property.RRule;
import net.fortuna.ical4j.model.property.immutable.ImmutableCalScale;
import net.fortuna.ical4j.model.property.immutable.ImmutableVersion;
import net.fortuna.ical4j.transform.recurrence.Frequency;
import net.fortuna.ical4j.model.property.Uid;
import net.fortuna.ical4j.util.RandomUidGenerator;
import net.fortuna.ical4j.util.UidGenerator;

@Service
@RequiredArgsConstructor
public class BirthdayService {
  private final ArtistRepository artistRepository;

  public String getVCalendar() {
    List<Artist> artists = getArtistsWithBirthday();
    Calendar calendar = new Calendar();
    calendar.add(new ProdId("-//tsubuan.com//RxBD 1.0//EN"));
    calendar.add(ImmutableVersion.VERSION_2_0);
    calendar.add(ImmutableCalScale.GREGORIAN);
    calendar.add(new Description("誕生日のカレンダー"));
    artists.forEach(artist -> {
      calendar.add(createEvent(artist));
    });
    return calendar.toString();
  }

  private VEvent createEvent(Artist artist) {
    UidGenerator ug = new RandomUidGenerator();
    LocalDate birthday = artist.getBirthday();
    VEvent event = new VEvent(artist.getBirthday(), artist.getBirthday().plusDays(1L), artist.getName() + "さんの誕生日");
    event.add(new Uid(ug.generateUid().getValue()));
    event.add(new Description(DateTimeFormatter.ofPattern("yyyy年M月d日").format(birthday) + "生まれ"));
    Recur<LocalDate> recur = new Recur<>(Frequency.YEARLY, birthday.plusYears(100L));
    RRule<LocalDate> rrule = new RRule<>(recur);
    event.add(rrule);
    return event;
  }

  private List<Artist> getArtistsWithBirthday() {
    return artistRepository.findByBirthdayIsNotNull();
  }
}
