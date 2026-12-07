
package za.co.clinic.appointment.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.transaction.TransactionSystemException;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TransactionSystemException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleTransactionException(
            TransactionSystemException exception) {

        Throwable cause = exception.getRootCause();

        if (cause instanceof ConstraintViolationException validationException) {
            return validationException.getConstraintViolations()
                    .iterator()
                    .next()
                    .getMessage();
        }

        return "Unable to process appointment.";
    }
}
