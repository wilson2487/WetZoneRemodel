package com.wetzoneremodel.remodel.exception;

import com.wetzoneremodel.remodel.api.dto.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(ApiExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException exception) {
        String message = exception.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("請檢查表單內容。");
        return ResponseEntity.badRequest().body(new ApiError(false, message));
    }

    @ExceptionHandler(MailDeliveryException.class)
    public ResponseEntity<ApiError> handleMailDelivery(MailDeliveryException exception) {
        logger.warn("Contact form email was not sent: {}", exception.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(new ApiError(false, "郵件暫時無法送出，請稍後再試。"));
    }
}
