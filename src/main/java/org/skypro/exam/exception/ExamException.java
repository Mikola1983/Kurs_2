package org.skypro.exam.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

// Исключение для экзаменационных ошибок
public class ExamException extends ResponseStatusException {
    public ExamException(HttpStatus status, String reason) {
        super(status, reason);
    }
}

