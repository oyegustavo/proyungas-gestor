package ar.org.proyungas.domain.models;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Value;
import lombok.With;

@Builder
@Value
@With
public class TechnicalEvaluation {
	UUID id;
	VectorialLayer layer;
	User technician;
	LayerVersion layerVersion;
	String result;
	String observation;
	LocalDateTime createdAt;
}
