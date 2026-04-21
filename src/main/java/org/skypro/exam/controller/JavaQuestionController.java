package org.skypro.exam.controller;

import org.skypro.exam.entity.Question;
import org.skypro.exam.service.JavaQuestionService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

//Контроллер для управления вопросами по Java
@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final JavaQuestionService questionService;

    public JavaQuestionController(@Qualifier("javaQuestionService") JavaQuestionService questionService) {
        this.questionService = questionService;
    }

    // Добавление нового вопроса по Java
    @PostMapping("/add")
    public ResponseEntity<Question> addQuestion(
            @RequestParam String question,
            @RequestParam String answer) {
        Question newQuestion = new Question(question, answer, "Java");
        questionService.add(newQuestion);
        return ResponseEntity.status(201).body(newQuestion); // 201 Created
    }

    // Удаление вопроса по Java
    @DeleteMapping("/remove")
    public ResponseEntity<Boolean> removeQuestion(
            @RequestParam String question,
            @RequestParam String answer) {
        boolean removed = questionService.remove(new Question(question, answer, "Java"));
        return ResponseEntity.ok(removed);
    }

    // Получение всех вопросов по Java
    @GetMapping
    public ResponseEntity<Collection<Question>> getAllQuestions() {
        Collection<Question> allQuestions = questionService.getAll();
        return ResponseEntity.ok(allQuestions);
    }
}

