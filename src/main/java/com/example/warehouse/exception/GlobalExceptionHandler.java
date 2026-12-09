package com.example.warehouse.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.PessimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ModelAndView notFound(ResourceNotFoundException ex) {
        return errorView(HttpStatus.NOT_FOUND, "error/404", ex.getMessage());
    }

    @ExceptionHandler(BusinessException.class)
    public ModelAndView business(BusinessException ex) {
        return errorView(HttpStatus.BAD_REQUEST, "error/400", ex.getMessage());
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ModelAndView noResource(NoResourceFoundException ex) {
        return errorView(HttpStatus.NOT_FOUND, "error/404", "Запрошенная страница не найдена.");
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ModelAndView methodNotSupported(HttpRequestMethodNotSupportedException ex) {
        return errorView(HttpStatus.METHOD_NOT_ALLOWED, "error", "Метод запроса не поддерживается.");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ModelAndView typeMismatch(MethodArgumentTypeMismatchException ex) {
        return errorView(HttpStatus.BAD_REQUEST, "error/400", "Некорректный параметр запроса.");
    }

    @ExceptionHandler(BindException.class)
    public ModelAndView bindError(BindException ex) {
        return errorView(HttpStatus.BAD_REQUEST, "error/400", "Некорректный параметр запроса.");
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ModelAndView missingParameter(MissingServletRequestParameterException ex) {
        return errorView(HttpStatus.BAD_REQUEST, "error/400", "Не хватает обязательного параметра запроса.");
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ModelAndView dataIntegrity(DataIntegrityViolationException ex) {
        log.warn("Нарушение целостности данных", ex);
        return errorView(HttpStatus.CONFLICT, "error/400",
                "Не удалось сохранить данные: возможно, нарушено ограничение уникальности.");
    }

    @ExceptionHandler(PessimisticLockingFailureException.class)
    public ModelAndView concurrentUpdate(PessimisticLockingFailureException ex) {
        log.warn("Не удалось заблокировать данные из-за конкурентного изменения", ex);
        return errorView(HttpStatus.CONFLICT, "error/400",
                "Данные были изменены другим запросом. Повторите действие.");
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView unexpected(Exception ex) {
        log.error("Необработанная ошибка", ex);
        return errorView(HttpStatus.INTERNAL_SERVER_ERROR, "error/500",
                "Произошла внутренняя ошибка. Попробуйте повторить действие позже.");
    }

    private ModelAndView errorView(HttpStatus status, String view, String message) {
        ModelAndView modelAndView = new ModelAndView(view, Map.of("message", message));
        modelAndView.setStatus(status);
        return modelAndView;
    }
}
