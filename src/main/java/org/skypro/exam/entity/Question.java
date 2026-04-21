package org.skypro.exam.entity;

import java.util.Objects;

// Сущность вопроса для экзамена
public class Question {
    private final String question;
    private final String answer;
    private final String subject; // Новое поле для указания предмета

    public Question(String question, String answer, String subject) {
        this.question = question;
        this.answer = answer;
        this.subject = subject;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public String getSubject() {
        return subject;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Question question1 = (Question) o;
        return Objects.equals(question, question1.question) &&
                Objects.equals(answer, question1.answer) &&
                Objects.equals(subject, question1.subject);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, answer, subject);
    }
}

