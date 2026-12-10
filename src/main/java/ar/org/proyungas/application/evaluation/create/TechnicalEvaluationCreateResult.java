package ar.org.proyungas.application.evaluation.create;

import java.time.LocalDateTime;
import java.util.UUID;

import ar.org.proyungas.application.action.get.byactionnumber.LayerVersionResult;
import ar.org.proyungas.application.plantype.create.LayerTemplateResult;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class TechnicalEvaluationCreateResult {
    UUID id;
    LayerTemplateResult layer;
    UUID technicianId;
    LayerVersionResult layerVersion;
    String result;
    String observation;
    LocalDateTime createdAt;
}
