package ar.org.proyungas.application.evaluation.create;

import java.time.LocalDateTime;
import java.util.UUID;

import ar.org.proyungas.application.action.get.byactionnumber.LayerVersionResult;
import ar.org.proyungas.application.plantype.create.LayerTemplateCommand;
import ar.org.proyungas.application.plantype.create.LayerTemplateResult;
import ar.org.proyungas.application.vectoriallayer.create.LayerVersionCommand;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TechnicalEvaluationCreateCommand {
    UUID id;
    LayerTemplateCommand layer;
    UUID technicianId;
    LayerVersionCommand layerVersion;
    String result;
    String observation;
    LocalDateTime createdAt;
}
