package com.studyplanner.controller;

import com.studyplanner.model.Subject;
import com.studyplanner.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/subjects") @CrossOrigin(origins="*")
public class SubjectController {
    @Autowired private SubjectService svc;

    @GetMapping  public ResponseEntity<List<Subject>> all() { return ResponseEntity.ok(svc.getAll()); }

    @PostMapping public ResponseEntity<Subject> add(@Valid @RequestBody Subject s) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.add(s));
    }

    @PatchMapping("/{id}/completion")
    public ResponseEntity<Subject> completion(@PathVariable String id, @RequestBody Map<String,Integer> b) {
        return svc.updateCompletion(id, b.getOrDefault("completionPercent",0))
                  .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        return svc.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
