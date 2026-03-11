package com.studyplanner.service;

import com.studyplanner.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;

/**
 * Generates a 3-day study plan.
 *
 * Priority rule: ≤ 7 days → CRITICAL
 *
 * Hours = ceil( baseHours × remainingFactor )
 * Urgency = (hours × remainingPercent) / max(daysLeft, 1)
 * All days are always shown even if no sessions (free day shown explicitly).
 */
@Service
public class StudyPlanService {

    private static final int DAYS         = 3;
    private static final int MAX_PER_DAY  = 5;
    private static final int MAX_HOURS    = 9;

    @Autowired private SubjectService subjectService;

    public List<DayPlan> generatePlan() {
        List<Subject> subjects = subjectService.getAll();
        List<DayPlan> plan     = new ArrayList<>();
        LocalDate today        = LocalDate.now();

        for (int d = 0; d < DAYS; d++) {
            LocalDate  date    = today.plusDays(d);
            DayPlan    dayPlan = new DayPlan(date);

            List<StudySession> candidates = new ArrayList<>();
            for (Subject s : subjects) {
                long daysLeft = s.getExamDate().toEpochDay() - date.toEpochDay();
                if (daysLeft <= 0)               continue;
                if (s.getCompletionPercent() >= 100) continue;

                Priority priority = priorityForDays(daysLeft);
                double   rem      = s.getRemainingFactor();
                int      hrs      = (int) Math.ceil(priority.getBaseHours() * rem);
                if (hrs < 1) hrs  = 1;

                StudySession sess = new StudySession();
                sess.setDate(date);
                sess.setSubjectId(s.getId());
                sess.setSubjectName(s.getName());
                sess.setSubjectColor(s.getColor());
                sess.setPriority(priority);
                sess.setRecommendedHours(hrs);
                sess.setCompletionPercent(s.getCompletionPercent());
                sess.setRemainingPercent(100 - s.getCompletionPercent());
                sess.setDaysUntilExam(daysLeft);
                sess.setTopic(pickTopic(s, d));
                sess.setUrgencyNote(buildNote(s, daysLeft, hrs));
                candidates.add(sess);
            }

            // Sort by urgency
            candidates.sort((a, b) -> Double.compare(urgency(b), urgency(a)));

            int used = 0;
            for (StudySession sess : candidates) {
                if (dayPlan.getSessions().size() >= MAX_PER_DAY) break;
                if (used >= MAX_HOURS) break;
                int allowed = MAX_HOURS - used;
                sess.setRecommendedHours(Math.min(sess.getRecommendedHours(), allowed));
                dayPlan.getSessions().add(sess);
                used += sess.getRecommendedHours();
            }
            plan.add(dayPlan);
        }
        return plan;
    }

    private Priority priorityForDays(long d) {
        if (d <= 7)  return Priority.CRITICAL;
        if (d <= 14) return Priority.HIGH;
        if (d <= 21) return Priority.MEDIUM;
        return Priority.LOW;
    }

    private double urgency(StudySession s) {
        return (s.getRecommendedHours() * s.getRemainingPercent()) / (double) Math.max(s.getDaysUntilExam(), 1);
    }

    private String pickTopic(Subject s, int dayOffset) {
        int pct = s.getCompletionPercent();
        String[][] pool = {
            {"Review core concepts","Revisit chapter summaries"},
            {"Practice problems","Targeted problem sets"},
            {"Past papers & mock tests","Simulate exam conditions"}
        };
        String[] pair = pool[dayOffset % pool.length];
        return pct >= 50 ? pair[1] : pair[0];
    }

    private String buildNote(Subject s, long days, int hours) {
        int pct = s.getCompletionPercent();
        String daysStr = days == 1 ? "1 day" : days + " days";
        if (pct == 0)  return "Not started — " + hours + "h to build foundation. " + daysStr + " left.";
        if (pct == 25) return "Early stage — " + hours + "h on core chapters. " + daysStr + " left.";
        if (pct == 50) return "Halfway — " + hours + "h on practice & gaps. " + daysStr + " left.";
        if (pct == 75) return "Final push — " + hours + "h: mock tests & polish. " + daysStr + " left.";
        return hours + "h revision session. " + daysStr + " until exam.";
    }
}
