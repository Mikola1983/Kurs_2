package org.skypro.exam.service;

import org.skypro.exam.entity.Question;
import org.skypro.exam.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MathQuestionService implements QuestionService {

    private final QuestionRepository questionRepository;
    private final Random random = new Random();

    public MathQuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @Override
    public Set<Question> add(String question, String answer) {
        Question newQuestion = new Question(question, answer, "Math");
        questionRepository.add(newQuestion);
        return new HashSet<>(questionRepository.getQuestionsBySubject("Math"));
    }

    @Override
    public Set<Question> add(Question question) {
        questionRepository.add(question);
        return new HashSet<>(questionRepository.getQuestionsBySubject("Math"));
    }

    @Override
    public boolean remove(Question question) {
        return questionRepository.remove(question);
    }

    @Override
    public Set<Question> getAll() {
        return new HashSet<>(questionRepository.getQuestionsBySubject("Math"));
    }

    @Override
    public Question getRandomQuestion() {
        Set<Question> mathQuestions = questionRepository.getQuestionsBySubject("Math");
        if (mathQuestions.isEmpty()) {
            return null;
        }
        int randomIndex = random.nextInt(mathQuestions.size());
        return (Question) mathQuestions.toArray()[randomIndex];
    }

    @Override
    public Set<Question> getQuestionSet() {
        return questionRepository.getQuestionsBySubject("Math");
    }
}

