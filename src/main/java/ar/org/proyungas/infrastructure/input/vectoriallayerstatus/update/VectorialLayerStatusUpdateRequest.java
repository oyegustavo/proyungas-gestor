package ar.org.proyungas.infrastructure.input.vectoriallayerstatus.update;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VectorialLayerStatusUpdateRequest {
	String status;
	String observation;
}
