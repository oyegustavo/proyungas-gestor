package ar.org.proyungas.infrastructure.input.evaluation.create;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ar.org.proyungas.application.evaluation.create.TechnicalEvaluationCreator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/technical-evaluation")
@Slf4j
@AllArgsConstructor
public class TechnicalEvaluationCreateRestAdapter {

    private final TechnicalEvaluationCreator creator;

    private final TechnicalEvaluationCreateRestMapper mapper;

    @Operation(
    	    summary = "Technical Evaluation Create",
    	    tags = "Technical Evaluation",
    	    requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
    	        content = @Content(
    	            examples = @ExampleObject(
    	                value = """
    	                {
    	                  "layer": {
    	                    "id": "c644bd76-9ac8-4e1a-a9c4-316ed8aac886"
    	                  },
    	                  "technician": {
    	                    "id": 1
    	                  },
    	                  "layer_version": {
    	                    "layer_template": {
    	                      "id": "c644bd76-9ac8-4e1a-a9c4-316ed8aac886"
    	                    },
    	                    "version_number": 1,
    	                    "formatt": "shp",
    	                    "original_number": "layer_v1.shp",
    	                    "minio_path": "layers/2026/10/layer_v1.shp",
    	                    "minio_bucket": "vectorial-layers",
    	                    "bytes_size": 123456,
    	                    "hash_sha256": "abcdef1234567890abcdef1234567890abcdef1234567890abcdef1234567890",
    	                    "coords_system": "EPSG:4326",
    	                    "uploaded_by_id": 1
    	                  },
    	                  "result": "APPROVED",
    	                  "observation": "Valid layer"
    	                }
    	                """
    	            )
    	        )
    	    )
    	)
    @ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Created"),
            @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content),
            @ApiResponse(responseCode = "503", description = "Service unavailable", content = @Content) })

    @PostMapping
    public ResponseEntity<TechnicalEvaluationCreateResponse> perform(@RequestBody @Valid TechnicalEvaluationCreateRequest layerTemplateCreateRequest
    		, HttpServletRequest request) {
        log.info("Start executing service POST /technical-evaluation - REQUEST: {}", request);
        return new ResponseEntity<>(mapper.toResponse(creator.perform(mapper.toCommand(layerTemplateCreateRequest), request)),
                HttpStatus.CREATED);
    }
}
