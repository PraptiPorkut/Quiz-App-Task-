package com.example.quizapp.service;

import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    public List<Map<String, Object>> getQuizQuestions() {
        List<QuizQuestion> list = quizRepository.getAllQuestions();
        List<Map<String, Object>> response = new ArrayList<>();

        for (QuizQuestion q : list) {
            Map<String, Object> obj = new HashMap<>();
            obj.put("id", q.getId());
            obj.put("question", q.getQuestion());
            obj.put("options", List.of(q.getOptionA(), q.getOptionB(), q.getOptionC(), q.getOptionD()));
            response.add(obj);
        }

        return response;
    }

    public int calculateScore(Map<Integer, String> answers) {
        List<QuizQuestion> questions = quizRepository.getAllQuestions();
        int score = 0;

        for (QuizQuestion q : questions) {
            String submitted = answers.get(q.getId());
            if (submitted != null && submitted.equalsIgnoreCase(q.getCorrectOption())) {
                score++;
            }
        }

        return score;
    }
}
