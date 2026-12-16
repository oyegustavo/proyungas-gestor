package ar.org.proyungas.application.vectoriallayer.updatestatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VectorialLayerStatusUpdateCommand {
	String status;
	String observation;
}
