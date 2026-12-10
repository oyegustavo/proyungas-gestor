package ar.org.proyungas.application.evaluation.create;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.domain.models.TechnicalEvaluation;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TechnicalEvaluationCreateMapper {
	TechnicalEvaluationCreateResult toResult(TechnicalEvaluation domain);
    @Mapping(target = "layerVersion.uploadedById", ignore = true)
	TechnicalEvaluation toDomain(TechnicalEvaluationCreateCommand command);
}
