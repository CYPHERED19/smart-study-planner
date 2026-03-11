package com.studyplanner.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class Subject {
    private String id;

    @NotBlank(message = "Subject name is required")
    private String name;

    @NotNull(message = "Exam date is required")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate examDate;

    private int completionPercent = 0;
    private String color;

    public Subject() { this.id = UUID.randomUUID().toString(); }

    public long getDaysUntilExam() {
        return ChronoUnit.DAYS.between(LocalDate.now(), examDate);
    }

    /**
     * ≤ 7 days → CRITICAL
     * ≤ 14 days → HIGH
     * ≤ 21 days → MEDIUM
     * else → LOW
     */
    public Priority getPriority() {
        long d = getDaysUntilExam();
        if (d < 0)   return Priority.PAST;
        if (d <= 7)  return Priority.CRITICAL;
        if (d <= 14) return Priority.HIGH;
        if (d <= 21) return Priority.MEDIUM;
        return Priority.LOW;
    }

    public double getRemainingFactor() { return (100 - completionPercent) / 100.0; }

    // Getters / setters
    public String getId()                  { return id; }
    public void   setId(String id)         { this.id = id; }
    public String getName()                { return name; }
    public void   setName(String n)        { this.name = n; }
    public LocalDate getExamDate()         { return examDate; }
    public void   setExamDate(LocalDate d) { this.examDate = d; }
    public int    getCompletionPercent()   { return completionPercent; }
    public void   setCompletionPercent(int p) { this.completionPercent = Math.max(0, Math.min(100, p)); }
    public String getColor()               { return color; }
    public void   setColor(String c)       { this.color = c; }
}
