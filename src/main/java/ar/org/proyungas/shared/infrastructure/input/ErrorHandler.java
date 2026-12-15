package ar.org.proyungas.shared.infrastructure.input;


import java.util.ArrayList;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import lombok.Builder;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@ControllerAdvice(basePackages = "ar.org.proyungas")
public class ErrorHandler {

    @ExceptionHandler(Throwable.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ErrorResponse> handle(Throwable ex) {
        ex.printStackTrace();
        return buildResponseError(HttpStatus.INTERNAL_SERVER_ERROR, ErrorCode.INTERNAL_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(MethodArgumentNotValidException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.BAD_REQUEST_ERROR, ex);
    }

    @ExceptionHandler(DataAccessException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public ResponseEntity<ErrorResponse> handle(DataAccessException ex) {
        log.error("Database error", ex);
        return buildResponseError(HttpStatus.SERVICE_UNAVAILABLE, ErrorCode.DATABASE_ERROR);
    }

    @ExceptionHandler(DatabaseConnectionException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public ResponseEntity<ErrorResponse> handle(DatabaseConnectionException ex) {
        log.error("Database error", ex);
        return buildResponseError(HttpStatus.SERVICE_UNAVAILABLE, ErrorCode.DATABASE_ERROR);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(MethodArgumentTypeMismatchException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.BAD_REQUEST_ERROR);
    }
    
    @ExceptionHandler(ActionBadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(ActionBadRequestException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.INVALID_ACTION_ERROR);
    }
    
    @ExceptionHandler(PlanTypeBadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(PlanTypeBadRequestException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.INVALID_PLAN_TYPE_ERROR);
    }
    
    @ExceptionHandler(JsonSerializerException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(JsonSerializerException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.JSON_SERIALIZER_ERROR);
    }
    
    @ExceptionHandler(AuditLogBadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(AuditLogBadRequestException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.AUDIT_LOG_BAD_REQUEST);
    }
    
    @ExceptionHandler(TechnicalEvaluationBadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(TechnicalEvaluationBadRequestException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.TECHNICAL_EVALUATION_BAD_REQUEST);
    }
    
    @ExceptionHandler(InvalidStatusProgressionException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(InvalidStatusProgressionException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.INVALID_STATUS_PROGRESSION_ERROR);
    }
    
    @ExceptionHandler(VectorialLayerBadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(VectorialLayerBadRequestException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.INVALID_VECTORIAL_LAYER_ERROR);
    }
    
    @ExceptionHandler(LayerVersionBadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(LayerVersionBadRequestException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.INVALID_LAYER_VERSION_ERROR);
    }
    
    @ExceptionHandler(EmailNotificationBadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(EmailNotificationBadRequestException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.EMAIL_NOTIFICATION_ERROR);
    }
    
    @ExceptionHandler(ForbiddenActionApplicantException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(ForbiddenActionApplicantException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.FORBIDDEN_ACTION_APPLICANT);
    }
    
    @ExceptionHandler(InvalidActionApplicantException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(InvalidActionApplicantException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.INVALID_ACTION_APPLICANT_ERROR);
    }
    
    @ExceptionHandler(InetAddressException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(InetAddressException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.INET_ADDRESS_ERROR);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(HttpRequestMethodNotSupportedException ex) {
        return buildResponseError(HttpStatus.METHOD_NOT_ALLOWED, ErrorCode.BAD_REQUEST_ERROR);
    }
    
    @ExceptionHandler(RepeatedActionNumberException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handle(RepeatedActionNumberException ex) {
        return buildResponseError(HttpStatus.BAD_REQUEST, ErrorCode.REPEATED_ACTION_NUMBER_ERROR);
    }
    
    @ExceptionHandler(PlanTypeNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ErrorResponse> handle(PlanTypeNotFoundException ex) {
        return buildResponseError(HttpStatus.NOT_FOUND, ErrorCode.PLAN_TYPE_NOT_FOUND);
    }
    
    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ErrorResponse> handle(UserNotFoundException ex) {
        return buildResponseError(HttpStatus.NOT_FOUND, ErrorCode.USER_NOT_FOUND);
    }
    
    @ExceptionHandler(LayerTemplateNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ErrorResponse> handle(LayerTemplateNotFoundException ex) {
        return buildResponseError(HttpStatus.NOT_FOUND, ErrorCode.LAYER_TEMPLATE_NOT_FOUND_ERROR);
    }
    
    @ExceptionHandler(LayerVersionNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ErrorResponse> handle(LayerVersionNotFoundException ex) {
        return buildResponseError(HttpStatus.NOT_FOUND, ErrorCode.LAYER_VERSION_NOT_FOUND_ERROR);
    }
    
    @ExceptionHandler(VectorialLayerNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ErrorResponse> handle(VectorialLayerNotFoundException ex) {
        return buildResponseError(HttpStatus.NOT_FOUND, ErrorCode.VECTORIAL_LAYER_NOT_FOUND);
    }
    
    @ExceptionHandler(ActionNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ErrorResponse> handle(ActionNotFoundException ex) {
        return buildResponseError(HttpStatus.NOT_FOUND, ErrorCode.ACTION_NOT_FOUND);
    }

    private ResponseEntity<ErrorResponse> buildResponseError(
            HttpStatus httpStatus,
            ErrorCode errorCode,
            MethodArgumentNotValidException ex) {

        ArrayList<String> errors = new ArrayList<>();

        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.add(fieldName.concat(": ").concat(errorMessage));
        });

        final var response = ErrorResponse.builder()
                .code(errorCode.getCode())
                .message(String.join(", ", errors))
                .build();

        return new ResponseEntity<>(response, httpStatus);
    }

    private ResponseEntity<ErrorResponse> buildResponseError(HttpStatus httpStatus, ErrorCode errorCode) {
        final var response = ErrorResponse.builder()
                .code(errorCode.getCode())
                .message(errorCode.getReason())
                .build();

        return new ResponseEntity<>(response, httpStatus);
    }

    private ResponseEntity<ErrorResponse> buildResponseError(HttpStatus httpStatus, String message) {
        final var response = ErrorResponse.builder()
                .message(message)
                .build();

        return new ResponseEntity<>(response, httpStatus);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
        Throwable cause = ex.getCause();
        String message = "Invalid request payload";

        if (cause instanceof JsonMappingException && cause.getCause() != null) {
            message = cause.getCause().getMessage();
        } else if (cause != null && cause.getMessage() != null) {
            message = cause.getMessage();
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                java.util.Map.of(
                        "code", "BAD_REQUEST",
                        "message", message
                )
        );
    }

    @Builder
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    private static class ErrorResponse {

        @JsonProperty
        String code;
        @JsonProperty
        String message;
    }
}
