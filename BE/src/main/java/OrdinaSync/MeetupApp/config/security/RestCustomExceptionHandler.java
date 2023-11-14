package OrdinaSync.MeetupApp.config.security;

import OrdinaSync.MeetupApp.serviceimpl.exception.ErrorResponse;
import OrdinaSync.MeetupApp.serviceimpl.exception.InvalidCredentialsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@ControllerAdvice
public class RestCustomExceptionHandler extends ResponseEntityExceptionHandler {


    @ExceptionHandler(value = {RuntimeException.class})
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<Object> handleUnknownRuntimeError(final RuntimeException error) {

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ErrorResponse.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .message(error.getMessage())
                .build());
    }

    //TODO Accessdenied exception

    //TODO handle invalid credentials

    @ExceptionHandler(value = {ResponseStatusException.class})
    public ResponseEntity<Object> handleResponseStatusException(final ResponseStatusException error) {
        return ResponseEntity.status(error.getStatusCode()).body(ErrorResponse.builder()
                .status(error.getStatusCode().value())
                .error(error.getStatusCode().toString())
                .message(error.getReason())
                .build());
    }

    @ExceptionHandler(value = {EntityNotFoundException.class})
    public ResponseEntity<Object> handleEntityNotFoundException(final EntityNotFoundException error) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ErrorResponse.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .message(error.getMessage())
                .build());
    }

//    @ExceptionHandler(value = {ConstraintViolationException.class})
//    public ResponseEntity<Object> handleConstraintViolationException(final ConstraintViolationException error) {
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(convertToResponseBody(error));
//    }

    @ExceptionHandler(value = {InvalidCredentialsException.class})
    public ResponseEntity<Object> handleInvalidCredentialsException(final InvalidCredentialsException error) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ErrorResponse.builder()
                .status(HttpStatus.UNAUTHORIZED.value())
                .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                .message(error.getMessage())
                .build());
    }

    @ExceptionHandler(value = {AccessDeniedException.class})
    public ResponseEntity<Object> handleAccessDeniedException(final AccessDeniedException error) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ErrorResponse.builder()
                .status(HttpStatus.FORBIDDEN.value())
                .error(HttpStatus.FORBIDDEN.getReasonPhrase())
                .message(error.getMessage())
                .build());
    }






    private List<ValidationErrorDTO> convertToResponseBody(final MethodArgumentNotValidException error) {
        final BindingResult bindingResult = error.getBindingResult();
        final List<ValidationErrorDTO> result = new ArrayList<>();
        if (bindingResult.hasErrors()) {
            bindingResult.getAllErrors()
                    .forEach(validationError -> {
                        if (validationError instanceof final FieldError fieldError) {
                            result.add(new ValidationErrorDTO(fieldError.getField(), fieldError.getDefaultMessage()));
                        } else {
                            result.add(new ValidationErrorDTO(validationError.getObjectName(), validationError.getDefaultMessage()));
                        }
                    });
        } else {
//            log.warn("MethodArgumentNotValidException without binding result errors {}", kv(ERROR_LOG_FIELD, error));
        }
        return result;
    }

//    private List<ValidationErrorDTO> convertToResponseBody(final ConstraintViolationException error) {
//        if (CollectionUtils.isEmpty(error.getConstraintViolations())) {
////            log.warn("Empty constraints violation for error: {}", error.getMessage());
//            return Collections.emptyList();
//        }
//
//        final List<ValidationErrorDTO> result = new ArrayList<>();
//        error.getConstraintViolations().forEach(constraintViolation -> {
//                    final String field = constraintViolation.getPropertyPath() != null ? constraintViolation.getPropertyPath().toString() : "unknown field";
//                    result.add(new ValidationErrorDTO(field, constraintViolation.getMessage()));
//                }
//        );
//        return result;
//    }

    @RequiredArgsConstructor
    @Getter
    private static class ValidationErrorDTO {
        private final String field;
        private final String error;
    }
}
