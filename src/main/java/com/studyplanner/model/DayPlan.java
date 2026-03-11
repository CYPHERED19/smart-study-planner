package com.studyplanner.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import java.util.*;

public class DayPlan {
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
    private String  dayLabel;
    private boolean today;
    private List<StudySession> sessions = new ArrayList<>();

    public DayPlan() {}

    public DayPlan(LocalDate date) {
        this.date  = date;
        this.today = date.equals(LocalDate.now());
        String dow = date.getDayOfWeek().toString();
        dow = dow.charAt(0) + dow.substring(1).toLowerCase();
        String mon = date.getMonth().toString();
        mon = mon.charAt(0) + mon.substring(1).toLowerCase();
        this.dayLabel = dow + ", " + mon + " " + date.getDayOfMonth();
    }

    public int getTotalHours() { return sessions.stream().mapToInt(StudySession::getRecommendedHours).sum(); }

    public LocalDate getDate()               { return date; }
    public void      setDate(LocalDate d)    { this.date = d; }
    public String    getDayLabel()           { return dayLabel; }
    public void      setDayLabel(String l)   { this.dayLabel = l; }
    public boolean   isToday()               { return today; }
    public void      setToday(boolean t)     { this.today = t; }
    public List<StudySession> getSessions()  { return sessions; }
    public void setSessions(List<StudySession> s) { this.sessions = s; }
}
