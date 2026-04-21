package org.skypro.exam.service;

import org.skypro.exam.entity.Question;
import org.skypro.exam.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.*;

//Реализация сервиса для работы с вопросами по Java
@Service
public class JavaQuestionService implements QuestionService {

    private final QuestionRepository questionRepository;
    private final Random random = new Random();

    public JavaQuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @Override
    public Set<Question> add(String question, String answer) {
        Question newQuestion = new Question(question, answer, "Java");
        questionRepository.add(newQuestion);
        return new HashSet<>(questionRepository.getQuestionsBySubject("Java"));
    }

    @Override
    public Set<Question> add(Question question) {
        questionRepository.add(question);
        return new HashSet<>(questionRepository.getQuestionsBySubject("Java"));
    }

    @Override
    public boolean remove(Question question) {
        return questionRepository.remove(question);
    }

    @Override
    public Set<Question> getAll() {
        return new HashSet<>(questionRepository.getQuestionsBySubject("Java"));
    }

    @Override
    public Question getRandomQuestion() {
        Set<Question> javaQuestions = questionRepository.getQuestionsBySubject("Java");
        if (javaQuestions.isEmpty()) {
            return null;
        }
        int randomIndex = random.nextInt(javaQuestions.size());
        return (Question) javaQuestions.toArray()[randomIndex];
    }

    @Override
    public Set<Question> getQuestionSet() {
        return questionRepository.getQuestionsBySubject("Java");
    }
}
