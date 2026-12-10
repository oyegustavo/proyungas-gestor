package ar.org.proyungas.domain.models;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Value;

@Builder
@Value
public class TechnicalEvaluation {
	    UUID id;
	    LayerTemplate layer;
	    UUID technicianId;
	    LayerVersion layerVersion;
	    String result;
	    String observation;
	    LocalDateTime createdAt;
}
