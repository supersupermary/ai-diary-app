package com.aidiary.service;

import com.aidiary.entity.Thought;
import com.aidiary.repository.ThoughtRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ThoughtService {
    @Autowired
    private ThoughtRepository thoughtRepository;

    public List<Thought> getAllThoughts() {
        return thoughtRepository.findAll();
    }

    public Optional<Thought> getThoughtById(Long id) {
        return thoughtRepository.findById(id);
    }

    public Thought createThought(Thought thought) {
        return thoughtRepository.save(thought);
    }

    public Thought updateThought(Long id, Thought thoughtDetails) {
        Thought thought = thoughtRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Thought not found"));
        
        thought.setTitle(thoughtDetails.getTitle());
        thought.setContent(thoughtDetails.getContent());
        
        return thoughtRepository.save(thought);
    }

    public void deleteThought(Long id) {
        thoughtRepository.deleteById(id);
    }
}