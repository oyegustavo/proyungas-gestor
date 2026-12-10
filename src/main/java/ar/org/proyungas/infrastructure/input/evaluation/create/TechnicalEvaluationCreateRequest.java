package ar.org.proyungas.infrastructure.input.evaluation.create;

import java.time.LocalDateTime;
import java.util.UUID;

import ar.org.proyungas.domain.models.LayerTemplate;
import ar.org.proyungas.domain.models.LayerVersion;
import ar.org.proyungas.infrastructure.input.plantype.create.LayerTemplateRequest;
import ar.org.proyungas.infrastructure.input.vectoriallayer.create.LayerVersionRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TechnicalEvaluationCreateRequest {
    LayerTemplateRequest layer;
    UUID technicianId;
    LayerVersionRequest layerVersion;
    String result;
    String observation;
    LocalDateTime createdAt;
}
