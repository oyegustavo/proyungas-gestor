package ar.org.proyungas.infrastructure.input.evaluation.update;

import java.time.LocalDateTime;

import ar.org.proyungas.infrastructure.input.action.create.UserRequest;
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
public class TechnicalEvaluationUpdateRequest {
    LayerTemplateRequest layer;
    UserRequest technician;
    LayerVersionRequest layerVersion;
    String result;
    String observation;
    LocalDateTime createdAt;
}
