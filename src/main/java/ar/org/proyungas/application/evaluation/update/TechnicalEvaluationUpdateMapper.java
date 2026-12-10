package ar.org.proyungas.application.evaluation.update;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.domain.models.TechnicalEvaluation;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TechnicalEvaluationUpdateMapper {
	
    @Mapping(target = "layerVersion.uploadedById", ignore = true)
	TechnicalEvaluation toDomain(TechnicalEvaluationUpdateCommand command);
}
