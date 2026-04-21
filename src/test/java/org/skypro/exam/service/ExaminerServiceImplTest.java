package org.skypro.exam.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.exam.entity.Question;
import org.skypro.exam.exception.ExamException;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Тестовый класс для проверки функциональности ExaminerServiceImpl.
// Проверяет: генерацию корректного количества вопросов
// обработку ошибок при запросе слишком большого количества вопросов

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    void testGetQuestions_ValidAmount_ShouldReturnShuffledQuestions() {
        Set<Question> questions = new HashSet<>();
        questions.add(new Question("Вопрос 1", "Ответ 1", "Java"));
        questions.add(new Question("Вопрос 2", "Ответ 2", "Math"));
        questions.add(new Question("Вопрос 3", "Ответ 3", "Java"));
        when(questionService.getQuestionSet()).thenReturn(questions);
        List<Question> result = (List<Question>) examinerService.getQuestions(2);
        assertEquals(2, result.size());
        assertTrue(questions.containsAll(result));
        verify(questionService, times(1)).getQuestionSet();
    }

    @Test
    void testGetQuestions_AmountEqualsTotal_ShouldReturnAllShuffled() {
        Set<Question> questions = new HashSet<>();
        questions.add(new Question("Вопрос 1", "Ответ 1", "Math"));
        questions.add(new Question("Вопрос 2", "Ответ 2", "Java"));
        when(questionService.getQuestionSet()).thenReturn(questions);
        List<Question> result = (List<Question>) examinerService.getQuestions(2);
        assertEquals(2, result.size());
        assertTrue(questions.containsAll(result));
    }

    @Test
    void testGetQuestions_ZeroAmount_ShouldReturnEmptyList() {
        when(questionService.getQuestionSet()).thenReturn(new HashSet<>());
        List<Question> result = (List<Question>) examinerService.getQuestions(0);
        assertEquals(0, result.size());
    }

    @Test
    void testGetQuestions_AmountExceedsAvailable_ShouldThrowExamException() {
        Set<Question> questions = new HashSet<>();
        questions.add(new Question("Единственный вопрос", "Единственный ответ", "Math"));
        when(questionService.getQuestionSet()).thenReturn(questions);
        ExamException exception = assertThrows(
                ExamException.class,
                () -> examinerService.getQuestions(5)
        );
        assertEquals("Requested amount (5) exceeds available questions (1)", exception.getReason());
        verify(questionService, times(1)).getQuestionSet();
    }

    @Test
    void testGetQuestions_EmptyQuestionSet_ShouldThrowException() {
        when(questionService.getQuestionSet()).thenReturn(Collections.emptySet());
        ExamException exception = assertThrows(
                ExamException.class,
                () -> examinerService.getQuestions(1)
        );
        assertEquals("Requested amount (1) exceeds available questions (0)", exception.getReason());
    }
}
