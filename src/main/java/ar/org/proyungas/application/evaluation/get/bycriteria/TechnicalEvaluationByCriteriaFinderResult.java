package ar.org.proyungas.application.evaluation.get.bycriteria;

import java.time.LocalDateTime;
import java.util.UUID;

import ar.org.proyungas.application.action.get.byactionnumber.LayerVersionResult;
import ar.org.proyungas.application.action.get.byactionnumber.VectorialLayerResult;
import ar.org.proyungas.domain.models.User;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class TechnicalEvaluationByCriteriaFinderResult {
	UUID id;
	VectorialLayerResult layer;
	User technician;
	LayerVersionResult layerVersion;
	String result;
	String observation;
	LocalDateTime createdAt;
}
