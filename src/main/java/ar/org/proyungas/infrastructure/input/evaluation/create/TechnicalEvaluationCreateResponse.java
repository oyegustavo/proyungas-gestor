package ar.org.proyungas.infrastructure.input.evaluation.create;

import java.time.LocalDateTime;
import java.util.UUID;

import ar.org.proyungas.infrastructure.input.plantype.create.LayerVersionResponse;
import ar.org.proyungas.infrastructure.input.plantype.create.UserResponse;
import ar.org.proyungas.infrastructure.input.plantype.create.VectorialLayerResponse;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class TechnicalEvaluationCreateResponse {
    UUID id;
    VectorialLayerResponse layer;
    UserResponse technician;
    LayerVersionResponse layerVersion;
    String result;
    String observation;
    LocalDateTime createdAt;
}
