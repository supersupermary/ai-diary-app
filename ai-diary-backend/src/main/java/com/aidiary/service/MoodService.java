package com.aidiary.service;

import com.aidiary.entity.Mood;
import com.aidiary.repository.MoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MoodService {
    @Autowired
    private MoodRepository moodRepository;

    public List<Mood> getAllMoods() {
        return moodRepository.findAll();
    }

    public Optional<Mood> getMoodById(Long id) {
        return moodRepository.findById(id);
    }

    public Mood createMood(Mood mood) {
        return moodRepository.save(mood);
    }

    public Mood updateMood(Long id, Mood moodDetails) {
        Mood mood = moodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mood not found"));
        
        mood.setContent(moodDetails.getContent());
        mood.setEmotionTag(moodDetails.getEmotionTag());
        mood.setSuggestion(moodDetails.getSuggestion());
        
        return moodRepository.save(mood);
    }

    public void deleteMood(Long id) {
        moodRepository.deleteById(id);
    }
}