package com.example.quizapp.controller;

import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @GetMapping("/questions")
    public List<Map<String, Object>> getQuestions() {
        return quizService.getQuizQuestions();
    }

    @PostMapping("/submit")
    public Map<String, Object> submitQuiz(@RequestBody Map<String, Map<String, String>> body) {
        Map<String, String> submittedAnswers = body.get("answers");

        Map<Integer, String> answers = new HashMap<>();
        submittedAnswers.forEach((k, v) -> answers.put(Integer.parseInt(k), v));

        int score = quizService.calculateScore(answers);

        return Map.of("score", score, "total", submittedAnswers.size());
    }

    @PostMapping("/question")
    public String addQuestion(@RequestBody QuizQuestion q) {
        quizService.addQuestion(q);
        return "Question added!";
    }
}
