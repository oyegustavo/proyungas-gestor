package ar.org.proyungas.infrastructure.input.evaluation.update;

import com.fasterxml.jackson.annotation.JsonProperty;

import ar.org.proyungas.infrastructure.input.action.create.UserRequest;
import ar.org.proyungas.infrastructure.input.evaluation.create.VectorialLayerRequest;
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
	VectorialLayerRequest layer;
    UserRequest technician;
    @JsonProperty("layer_version")
    LayerVersionRequest layerVersion;
    String result;
    String observation;
}
