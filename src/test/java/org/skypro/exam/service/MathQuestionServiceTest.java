package org.skypro.exam.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.exam.entity.Question;
import org.skypro.exam.repository.QuestionRepository;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class MathQuestionServiceTest {

    @Mock
    private QuestionRepository questionRepository;
    @InjectMocks
    private MathQuestionService mathQuestionService;
    private Question mathQuestion1;
    private Question mathQuestion2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mathQuestion1 = new Question("2 + 2 = ?", "4", "Math");
        mathQuestion2 = new Question("5 * 3 = ?", "15", "Math");
    }

    @Test
    void testAddStringQuestionShouldCallRepositoryAdd() {
        Set<Question> mockSet = new HashSet<>();
        mockSet.add(mathQuestion1);
        when(questionRepository.getQuestionsBySubject("Math")).thenReturn(mockSet);
        Set<Question> result = mathQuestionService.add("2 + 3 = ?", "5");
        verify(questionRepository, times(1)).add(any(Question.class));
        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testRemoveExistingQuestionShouldRemoveFromRepository() {
        when(questionRepository.remove(mathQuestion1)).thenReturn(true);
        boolean result = mathQuestionService.remove(mathQuestion1);
        assertTrue(result);
        verify(questionRepository, times(1)).remove(mathQuestion1);
    }

    @Test
    void testGetAllShouldReturnAllMathQuestions() {
        Set<Question> mathQuestions = new HashSet<>(Set.of(mathQuestion1, mathQuestion2));
        when(questionRepository.getQuestionsBySubject("Math")).thenReturn(mathQuestions);
        Set<Question> result = mathQuestionService.getAll();
        assertEquals(2, result.size());
        assertTrue(result.containsAll(Set.of(mathQuestion1, mathQuestion2)));
    }

    @Test
    void testGetRandomQuestionWhenNoQuestionsShouldReturnNull() {
        when(questionRepository.getQuestionsBySubject("Math")).thenReturn(new HashSet<>());
        Question randomQuestion = mathQuestionService.getRandomQuestion();
        assertNull(randomQuestion);
    }

    @Test
    void testGetRandomQuestionWithQuestionsShouldReturnRandomQuestion() {
        Set<Question> mathQuestions = new HashSet<>(Set.of(mathQuestion1, mathQuestion2));
        when(questionRepository.getQuestionsBySubject("Math")).thenReturn(mathQuestions);
        Question randomQuestion = mathQuestionService.getRandomQuestion();
        assertNotNull(randomQuestion);
        assertTrue(mathQuestions.contains(randomQuestion));
    }

    @Test
    void testGetQuestionSetShouldReturnQuestionsFromRepository() {
        Set<Question> expectedSet = new HashSet<>(Set.of(mathQuestion1, mathQuestion2));
        when(questionRepository.getQuestionsBySubject("Math")).thenReturn(expectedSet);
        Set<Question> result = mathQuestionService.getQuestionSet();
        assertEquals(expectedSet, result);
    }
}
