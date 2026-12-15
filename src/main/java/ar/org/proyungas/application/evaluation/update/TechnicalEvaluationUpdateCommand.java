package ar.org.proyungas.application.evaluation.update;

import java.util.UUID;

import ar.org.proyungas.application.action.create.UserCommand;
import ar.org.proyungas.application.evaluation.create.VectorialLayerCommand;
import ar.org.proyungas.application.vectoriallayer.create.LayerVersionCommand;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.With;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@With
public class TechnicalEvaluationUpdateCommand {
	UUID id;
	VectorialLayerCommand layer;
    UserCommand technician;
    LayerVersionCommand layerVersion;
    String result;
    String observation;
}
