package org.skypro.exam.service;

import org.skypro.exam.entity.Question;

import java.util.Collection;

//Сервис для генерации экзаменационных вопросов
public interface ExaminerService {
    Collection<Question> getQuestions(int amount);
}

