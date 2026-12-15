package ar.org.proyungas.application.evaluation.update;

import java.time.LocalDateTime;

import ar.org.proyungas.application.action.create.UserCommand;
import ar.org.proyungas.application.plantype.create.LayerTemplateCommand;
import ar.org.proyungas.application.vectoriallayer.create.LayerVersionCommand;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TechnicalEvaluationUpdateCommand {
    LayerTemplateCommand layer;
    UserCommand technician;
    LayerVersionCommand layerVersion;
    String result;
    String observation;
    LocalDateTime createdAt;
}
