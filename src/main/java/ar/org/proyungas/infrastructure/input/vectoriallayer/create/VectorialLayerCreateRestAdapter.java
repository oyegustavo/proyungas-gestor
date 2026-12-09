package ar.org.proyungas.infrastructure.input.vectoriallayer.create;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ar.org.proyungas.application.layer.create.LayerCreateDomainService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/vectorial-layer")
@Slf4j
@AllArgsConstructor
public class VectorialLayerCreateRestAdapter {
	
    private final LayerCreateDomainService creator;

    private final VectorialLayerCreateRestMapper mapper;

    @Operation(
            summary = "Vectorial Layer Create",
            tags = "Vectorial Layer",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                content = @Content(
                    schema = @Schema(implementation = VectorialLayerCreateRequest.class),
                    examples = {
                    		@ExampleObject(
                    			    name = "Create Vectorial Layers",
                    			    value = """
                    			    [
                    			      {
                    			        "template_layer": {
                    			          "id": "3fa85f64-5717-4562-b3fc-2c963f66afa6"
                    			        },
                    			        "action": {
                    			          "id": "11111111-2222-3333-4444-555555555555"
                    			        },
                    			        "layer_version": {
                    			          "layer_template": {
                    			            "id": "3fa85f64-5717-4562-b3fc-2c963f66afa6"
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
                    			        "technician_assigned_id": 1,
                    			        "reinstated_from_omitted": true
                    			      },
                    			      {
                    			        "template_layer": {
                    			          "id": "4fa85f64-5717-4562-b3fc-2c963f66afa7"
                    			        },
                    			        "action": {
                    			          "id": "11111111-2222-3333-4444-555555555555"
                    			        },
                    			        "layer_version": {
                    			          "layer_template": {
                    			            "id": "4fa85f64-5717-4562-b3fc-2c963f66afa7"
                    			          },
                    			          "version_number": 1,
                    			          "formatt": "gpkg",
                    			          "original_number": "roads.gpkg",
                    			          "minio_path": "layers/2026/10/roads.gpkg",
                    			          "minio_bucket": "vectorial-layers",
                    			          "bytes_size": 987654,
                    			          "hash_sha256": "1234567890abcdef1234567890abcdef1234567890abcdef1234567890abcdef",
                    			          "coords_system": "EPSG:22185",
                    			          "uploaded_by_id": 1
                    			        },
                    			        "technician_assigned_id": 1,
                    			        "reinstated_from_omitted": false
                    			      }
                    			    ]
                    			    """
                    			)
                    }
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
    public ResponseEntity<List<VectorialLayerCreateResponse>> perform(@RequestBody @Valid List<VectorialLayerCreateRequest> vectorialLayerCreateRequests
    		, HttpServletRequest request) {
        log.info("Start executing service POST /vectorial-layer - REQUEST: {}", vectorialLayerCreateRequests);
        return new ResponseEntity<>(mapper.toResponse(creator.perform(mapper.toCommand(vectorialLayerCreateRequests), request)),
                HttpStatus.CREATED);
    }
}
