package org.skypro.exam.service;

import org.skypro.exam.entity.Question;

import java.util.Collection;
import java.util.Set;

//Интерфейс для работы с вопросами по определённому предмету
public interface QuestionService {
    Set<Question> add(String question, String answer);

    Set<Question> add(Question question);

    boolean remove(Question question);

    Collection<Question> getAll();

    Question getRandomQuestion();

    Set<Question> getQuestionSet();

}
