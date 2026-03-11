package com.studyplanner.service;

import com.studyplanner.model.Subject;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SubjectService {
    private final Map<String, Subject> store = new ConcurrentHashMap<>();
    private static final String[] PALETTE = {
        "#3b82f6","#8b5cf6","#06b6d4","#f59e0b","#ec4899","#10b981","#f97316","#6366f1"
    };
    private int colorIdx = 0;

    public Subject add(Subject s) {
        s.setId(UUID.randomUUID().toString());
        s.setColor(PALETTE[colorIdx++ % PALETTE.length]);
        store.put(s.getId(), s);
        return s;
    }

    public List<Subject> getAll() {
        List<Subject> list = new ArrayList<>(store.values());
        list.sort(Comparator.comparing(Subject::getExamDate));
        return list;
    }

    public Optional<Subject> getById(String id) { return Optional.ofNullable(store.get(id)); }

    public Optional<Subject> updateCompletion(String id, int pct) {
        Subject s = store.get(id);
        if (s == null) return Optional.empty();
        s.setCompletionPercent(pct);
        return Optional.of(s);
    }

    public boolean delete(String id) { return store.remove(id) != null; }
}
