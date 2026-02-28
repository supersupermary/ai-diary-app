package com.aidiary.controller;

import com.aidiary.entity.Mood;
import com.aidiary.service.MoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/moods")
@CrossOrigin(origins = "*")
public class MoodController {
    @Autowired
    private MoodService moodService;

    @GetMapping
    public ResponseEntity<List<Mood>> getAllMoods() {
        List<Mood> moods = moodService.getAllMoods();
        return new ResponseEntity<>(moods, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mood> getMoodById(@PathVariable Long id) {
        Mood mood = moodService.getMoodById(id)
                .orElseThrow(() -> new RuntimeException("Mood not found"));
        return new ResponseEntity<>(mood, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Mood> createMood(@RequestBody Mood mood) {
        Mood createdMood = moodService.createMood(mood);
        return new ResponseEntity<>(createdMood, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mood> updateMood(@PathVariable Long id, @RequestBody Mood mood) {
        Mood updatedMood = moodService.updateMood(id, mood);
        return new ResponseEntity<>(updatedMood, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMood(@PathVariable Long id) {
        moodService.deleteMood(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}