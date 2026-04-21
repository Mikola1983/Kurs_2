package org.skypro.exam.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.exam.entity.Question;
import org.skypro.exam.repository.InMemoryQuestionRepository;

import java.util.Collection;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryQuestionRepositoryTest {

    private InMemoryQuestionRepository repository;
    private Question javaQuestion;
    private Question mathQuestion1;

    private Question anotherJavaQuestion;

    @BeforeEach
    void setUp() {
        repository = new InMemoryQuestionRepository();
        javaQuestion = new Question("Что такое Java?", "ООП язык программирования", "Java");
        mathQuestion1 = new Question("2 + 2", "4", "Math");
        anotherJavaQuestion = new Question("Что такое JVM?", "Виртуальная машина Java", "Java");
    }

    @Test
    void testAddShouldStoreQuestionInCorrectSubject() {
        repository.add(javaQuestion);
        repository.add(mathQuestion1);
        Set<Question> javaQuestions = repository.getQuestionsBySubject("Java");
        Set<Question> mathQuestions = repository.getQuestionsBySubject("Math");
        assertEquals(1, javaQuestions.size());
        assertEquals(1, mathQuestions.size());
        assertTrue(javaQuestions.contains(javaQuestion));
        assertTrue(mathQuestions.contains(mathQuestion1));
    }

    @Test
    void testRemoveExistingQuestionShouldReturnTrue() {
        repository.add(javaQuestion);
        boolean result = repository.remove(javaQuestion);
        assertTrue(result);
        assertTrue(repository.getQuestionsBySubject("Java").isEmpty());
    }

    @Test
    void testRemoveNonExistingQuestionShouldReturnFalse() {
        repository.add(javaQuestion);
        Question nonExistingQuestion = new Question("Не существующий вопрос", "Ответ", "Java");
        boolean result = repository.remove(nonExistingQuestion);
        assertFalse(result);
        assertEquals(1, repository.getQuestionsBySubject("Java").size());
    }

    @Test
    void testGetAllShouldReturnAllQuestionsFromAllSubjects() {
        repository.add(javaQuestion);
        repository.add(mathQuestion1);
        repository.add(anotherJavaQuestion);
        Collection<Question> allQuestions = repository.getAll();
        assertEquals(3, allQuestions.size());
        assertTrue(allQuestions.containsAll(
                Set.of(javaQuestion, mathQuestion1, anotherJavaQuestion)
        ));
    }

    @Test
    void testGetQuestionsBySubjectExistingSubjectShouldReturnCorrectSet() {
        repository.add(javaQuestion);
        repository.add(anotherJavaQuestion);
        repository.add(mathQuestion1);
        Set<Question> javaQuestions = repository.getQuestionsBySubject("Java");
        Set<Question> mathQuestions = repository.getQuestionsBySubject("Math");
        assertEquals(2, javaQuestions.size());
        assertEquals(1, mathQuestions.size());
        assertTrue(javaQuestions.containsAll(Set.of(javaQuestion, anotherJavaQuestion)));
        assertTrue(mathQuestions.contains(mathQuestion1));
    }

    @Test
    void testGetQuestionsBySubjectNonExistingSubjectShouldReturnEmptySet() {
        Set<Question> physicsQuestions = repository.getQuestionsBySubject("Physics");
        assertNotNull(physicsQuestions);
        assertTrue(physicsQuestions.isEmpty());
    }

    @Test
    void testAddDuplicateQuestionShouldNotIncreaseCount() {
        repository.add(javaQuestion);
        repository.add(javaQuestion); // Добавляем тот же вопрос повторно
        Set<Question> javaQuestions = repository.getQuestionsBySubject("Java");
        assertEquals(1, javaQuestions.size()); // Количество не увеличилось
    }

    @Test
    void testMultipleSubjectsShouldMaintainSeparateSets() {
        Question javaQ1 = new Question("Вопрос Java 1", "Ответ 1", "Java");
        Question javaQ2 = new Question("Вопрос Java 2", "Ответ 2", "Java");
        Question mathQ1 = new Question("Вопрос Math 1", "Ответ 1", "Math");
        Question mathQ2 = new Question("Вопрос Math 2", "Ответ 2", "Math");
        repository.add(javaQ1);
        repository.add(javaQ2);
        repository.add(mathQ1);
        repository.add(mathQ2);
        Set<Question> javaSet = repository.getQuestionsBySubject("Java");
        Set<Question> mathSet = repository.getQuestionsBySubject("Math");
        Collection<Question> all = repository.getAll();
        assertEquals(2, javaSet.size());
        assertEquals(2, mathSet.size());
        assertEquals(4, all.size());
        assertTrue(javaSet.containsAll(Set.of(javaQ1, javaQ2)));
        assertTrue(mathSet.containsAll(Set.of(mathQ1, mathQ2)));
    }
}
