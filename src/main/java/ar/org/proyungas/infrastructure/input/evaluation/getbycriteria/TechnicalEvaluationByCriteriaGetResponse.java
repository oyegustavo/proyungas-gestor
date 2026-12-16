package ar.org.proyungas.infrastructure.input.evaluation.getbycriteria;

import java.time.LocalDateTime;
import java.util.UUID;

import ar.org.proyungas.infrastructure.input.plantype.create.LayerVersionResponse;
import ar.org.proyungas.infrastructure.input.plantype.create.UserResponse;
import ar.org.proyungas.infrastructure.input.plantype.create.VectorialLayerResponse;
import lombok.Builder;
import lombok.Value;

@Builder
@Value
public class TechnicalEvaluationByCriteriaGetResponse {
	UUID id;
	VectorialLayerResponse layer;
	UserResponse technician;
	LayerVersionResponse layerVersion;
	String result;
	String observation;
	LocalDateTime createdAt;
}
