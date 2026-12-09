package ar.org.proyungas.infrastructure.input.vectoriallayer.update;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.application.vectoriallayer.update.VectorialLayerUpdateCommand;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VectorialLayerUpdateRestMapper {
	VectorialLayerUpdateCommand toCommand(VectorialLayerUpdateRequest request);
	List<VectorialLayerUpdateCommand> toCommand(List<VectorialLayerUpdateRequest> requests);
}
