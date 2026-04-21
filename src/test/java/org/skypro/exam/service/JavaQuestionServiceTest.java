package org.skypro.exam.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.exam.entity.Question;
import org.skypro.exam.repository.QuestionRepository;

import java.util.Collection;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

// Тестовый класс для проверки функциональности JavaQuestionService.
// Проверяет все методы интерфейса QuestionService:
// добавление вопросов (двумя способами), удаление вопросов, получение всех вопросов
// получение случайного вопроса, получение набора вопросов

@ExtendWith(MockitoExtension.class)
class JavaQuestionServiceTest {
    @Mock
    private QuestionRepository questionRepository;
    @InjectMocks
    private JavaQuestionService javaQuestionService;
    private Question question1;
    private Question question2;

    @BeforeEach
    void setUp() {
        //javaQuestionService = new JavaQuestionService();
        question1 = new Question("Что такое Java?", "Объектно-ориентированный язык программирования", "Java");
        question2 = new Question("Что такое JVM?", "Виртуальная машина Java", "Java");
    }

    @Test
    void testAddStringQuestionShouldAddToSet() {
        Set<Question> result = javaQuestionService.add("Новый вопрос", "Новый ответ");
        assertEquals(1, result.size());
        assertTrue(result.contains(new Question("Новый вопрос", "Новый ответ", "Java")));
    }

    @Test
    void testAddQuestionObjectShouldAddToSet() {
        Set<Question> result = javaQuestionService.add(question1);
        assertEquals(1, result.size());
        assertTrue(result.contains(question1));
    }

    @Test
    void testRemoveExistingQuestionShouldRemoveAndReturnTrue() {
        javaQuestionService.add(question1);
        boolean result = javaQuestionService.remove(question1);
        assertTrue(result);
        assertEquals(0, javaQuestionService.getQuestionSet().size());
    }

    @Test
    void testRemoveNonExistingQuestionShouldReturnFalse() {
        boolean result = javaQuestionService.remove(question1);
        assertFalse(result);
    }

    @Test
    void testGetAllWhenQuestionsExistShouldReturnAllQuestions() {
        javaQuestionService.add(question1);
        javaQuestionService.add(question2);
        Collection<Question> allQuestions = javaQuestionService.getAll();
        assertEquals(2, allQuestions.size());
        assertTrue(allQuestions.contains(question1));
        assertTrue(allQuestions.contains(question2));
    }

    @Test
    void testGetRandomQuestionWhenNoQuestionsShouldReturnNull() {
        Question randomQuestion = javaQuestionService.getRandomQuestion();
        assertNull(randomQuestion);
    }

    @Test
    void testGetRandomQuestionWhenQuestionsExistShouldReturnNonNull() {
        javaQuestionService.add(question1);
        Question randomQuestion = javaQuestionService.getRandomQuestion();
        assertNotNull(randomQuestion);
        assertEquals(question1, randomQuestion);
    }

    @Test
    void testGetQuestionSetShouldReturnOriginalSet() {
        javaQuestionService.add(question1);
        Set<Question> originalSet = javaQuestionService.getQuestionSet();
        javaQuestionService.add(question2);
        assertEquals(2, originalSet.size()); // Оригинальный сет изменился
        assertTrue(originalSet.contains(question2));
    }
}
