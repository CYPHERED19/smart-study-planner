package com.studyplanner.controller;

import com.studyplanner.model.DayPlan;
import com.studyplanner.service.StudyPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/plan") @CrossOrigin(origins="*")
public class StudyPlanController {
    @Autowired private StudyPlanService svc;

    @GetMapping
    public ResponseEntity<List<DayPlan>> plan() { return ResponseEntity.ok(svc.generatePlan()); }
}
