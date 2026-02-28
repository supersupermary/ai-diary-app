package com.aidiary.controller;

import com.aidiary.entity.Thought;
import com.aidiary.service.ThoughtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/thoughts")
@CrossOrigin(origins = "*")
public class ThoughtController {
    @Autowired
    private ThoughtService thoughtService;

    @GetMapping
    public ResponseEntity<List<Thought>> getAllThoughts() {
        List<Thought> thoughts = thoughtService.getAllThoughts();
        return new ResponseEntity<>(thoughts, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Thought> getThoughtById(@PathVariable Long id) {
        Thought thought = thoughtService.getThoughtById(id)
                .orElseThrow(() -> new RuntimeException("Thought not found"));
        return new ResponseEntity<>(thought, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Thought> createThought(@RequestBody Thought thought) {
        Thought createdThought = thoughtService.createThought(thought);
        return new ResponseEntity<>(createdThought, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Thought> updateThought(@PathVariable Long id, @RequestBody Thought thought) {
        Thought updatedThought = thoughtService.updateThought(id, thought);
        return new ResponseEntity<>(updatedThought, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteThought(@PathVariable Long id) {
        thoughtService.deleteThought(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}