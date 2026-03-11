package com.studyplanner.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class StudySession {
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
    private String subjectId, subjectName, subjectColor, topic, urgencyNote;
    private int recommendedHours, completionPercent, remainingPercent;
    private Priority priority;
    private long daysUntilExam;

    public StudySession() {}

    // Getters / setters
    public LocalDate getDate()                      { return date; }
    public void      setDate(LocalDate d)           { this.date = d; }
    public String    getSubjectId()                 { return subjectId; }
    public void      setSubjectId(String s)         { this.subjectId = s; }
    public String    getSubjectName()               { return subjectName; }
    public void      setSubjectName(String s)       { this.subjectName = s; }
    public String    getSubjectColor()              { return subjectColor; }
    public void      setSubjectColor(String s)      { this.subjectColor = s; }
    public String    getTopic()                     { return topic; }
    public void      setTopic(String t)             { this.topic = t; }
    public String    getUrgencyNote()               { return urgencyNote; }
    public void      setUrgencyNote(String n)       { this.urgencyNote = n; }
    public int       getRecommendedHours()          { return recommendedHours; }
    public void      setRecommendedHours(int h)     { this.recommendedHours = h; }
    public int       getCompletionPercent()         { return completionPercent; }
    public void      setCompletionPercent(int p)    { this.completionPercent = p; }
    public int       getRemainingPercent()          { return remainingPercent; }
    public void      setRemainingPercent(int p)     { this.remainingPercent = p; }
    public Priority  getPriority()                  { return priority; }
    public void      setPriority(Priority p)        { this.priority = p; }
    public long      getDaysUntilExam()             { return daysUntilExam; }
    public void      setDaysUntilExam(long d)       { this.daysUntilExam = d; }
}
