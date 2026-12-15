package ar.org.proyungas.infrastructure.input.evaluation.update;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ar.org.proyungas.application.evaluation.update.TechnicalEvaluationUpdater;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/technical-evaluation/{id}")
@Slf4j
@AllArgsConstructor
public class TechnicalEvaluationUpdateRestAdapter {
	
    private final TechnicalEvaluationUpdater updater;

    private final TechnicalEvaluationUpdateRestMapper mapper;

    @Operation(summary = "Technical Evaluation Update", tags = "Technical Evaluation")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Resource updated"),
            @ApiResponse(responseCode = "400", description = "Bad request", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden", content = @Content),
            @ApiResponse(responseCode = "404", description = "Not found", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content),
            @ApiResponse(responseCode = "503", description = "Service unavailable", content = @Content)
    })
    @PutMapping
    public ResponseEntity<Void> perform(
            @PathVariable UUID id,
            @RequestBody @Valid TechnicalEvaluationUpdateRequest technicalEvaluationUpdateRequest,
            HttpServletRequest request) {
        log.info("Starting executing service PUT /technical-evaluation/{id} - REQUEST: {}", id, technicalEvaluationUpdateRequest);

        updater.perform(mapper.toCommand(technicalEvaluationUpdateRequest).withId(id), request);
        
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }
}
