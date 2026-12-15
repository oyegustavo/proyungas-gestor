package ar.org.proyungas.application.evaluation.create;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.application.action.get.byactionnumber.LayerVersionResult;
import ar.org.proyungas.application.vectoriallayer.create.LayerVersionCommand;
import ar.org.proyungas.domain.models.LayerVersion;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LayerVersionCreateMapper {
	LayerVersionResult toResult(LayerVersion domain);
	LayerVersion toDomain(LayerVersionCommand command);
}
