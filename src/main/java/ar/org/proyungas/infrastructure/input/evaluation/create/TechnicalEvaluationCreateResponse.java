package ar.org.proyungas.infrastructure.input.evaluation.create;

import java.time.LocalDateTime;
import java.util.UUID;

import ar.org.proyungas.infrastructure.input.plantype.create.LayerTemplateResponse;
import ar.org.proyungas.infrastructure.input.plantype.create.LayerVersionResponse;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class TechnicalEvaluationCreateResponse {
    UUID id;
    LayerTemplateResponse layer;
    UUID technicianId;
    LayerVersionResponse layerVersion;
    String result;
    String observation;
    LocalDateTime createdAt;
}
