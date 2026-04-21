package org.skypro.exam.controller;

import org.skypro.exam.entity.Question;
import org.skypro.exam.service.MathQuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/exam/math")
public class MathQuestionController {

    private final MathQuestionService mathQuestionService;

    public MathQuestionController(MathQuestionService mathQuestionService) {
        this.mathQuestionService = mathQuestionService;
    }

    // Добавление математического вопроса
    @PostMapping("/add")
    public ResponseEntity<Question> addQuestion(
            @RequestParam String question,
            @RequestParam String answer) {
        Question newQuestion = new Question(question, answer, "Math");
        mathQuestionService.add(newQuestion);
        return ResponseEntity.status(201).body(newQuestion);
    }

    // Удаление математического вопроса
    @DeleteMapping("/remove")
    public ResponseEntity<Boolean> removeQuestion(
            @RequestParam String question,
            @RequestParam String answer) {
        boolean removed = mathQuestionService.remove(new Question(question, answer, "Math"));
        return ResponseEntity.ok(removed);
    }

    // Получение всех математических вопросов
    @GetMapping
    public ResponseEntity<Collection<Question>> getAllQuestions() {
        Collection<Question> allQuestions = mathQuestionService.getAll();
        return ResponseEntity.ok(allQuestions);
    }
}
