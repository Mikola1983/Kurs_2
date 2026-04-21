package org.skypro.exam.repository;

import org.skypro.exam.entity.Question;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryQuestionRepository implements QuestionRepository {

    private final Map<String, Set<Question>> questionsBySubject = new ConcurrentHashMap<>();

    @Override
    public void add(Question question) {
        String subject = question.getSubject();
        questionsBySubject.computeIfAbsent(subject, k -> new HashSet<>()).add(question);
    }

    @Override
    public boolean remove(Question question) {
        String subject = question.getSubject();
        Set<Question> subjectQuestions = questionsBySubject.get(subject);
        if (subjectQuestions != null) {
            return subjectQuestions.remove(question);
        }
        return false;
    }

    @Override
    public Collection<Question> getAll() {
        Set<Question> allQuestions = new HashSet<>();
        for (Set<Question> questions : questionsBySubject.values()) {
            allQuestions.addAll(questions);
        }
        return allQuestions;
    }

    @Override
    public Set<Question> getQuestionsBySubject(String subject) {
        return questionsBySubject.getOrDefault(subject, Collections.emptySet());
    }
}
