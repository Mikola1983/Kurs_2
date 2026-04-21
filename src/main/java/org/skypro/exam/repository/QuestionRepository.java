package org.skypro.exam.repository;

import org.skypro.exam.entity.Question;

import java.util.Collection;
import java.util.Set;

public interface QuestionRepository {
    void add(Question question);
    boolean remove(Question question);
    Collection<Question> getAll();
    Set<Question> getQuestionsBySubject(String subject); // Теперь возвращает Set
}

