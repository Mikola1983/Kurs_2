package org.skypro.exam.service;

import org.skypro.exam.entity.Question;
import org.skypro.exam.exception.ExamException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.*;

//Реализация сервиса генерации экзаменационных вопросов
@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final JavaQuestionService javaQuestionService;
    private final MathQuestionService mathQuestionService;

    public ExaminerServiceImpl(JavaQuestionService javaQuestionService,
                               MathQuestionService mathQuestionService) {
        this.javaQuestionService = javaQuestionService;
        this.mathQuestionService = mathQuestionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        Set<Question> allQuestions = new HashSet<>();
        allQuestions.addAll(javaQuestionService.getQuestionSet());
        allQuestions.addAll(mathQuestionService.getQuestionSet());

        if (amount > allQuestions.size()) {
            throw new ExamException(
                    HttpStatus.BAD_REQUEST,
                    "Запрашиваемое количество (" + amount + ") превышает доступное количество вопросов (" + allQuestions.size() + ")"
            );
        }

        List<Question> shuffledList = new ArrayList<>(allQuestions);
        Collections.shuffle(shuffledList);

        return shuffledList.subList(0, amount);
    }
}
