package ar.org.proyungas.infrastructure.input.evaluation.create;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.application.evaluation.create.TechnicalEvaluationCreateCommand;
import ar.org.proyungas.application.evaluation.create.TechnicalEvaluationCreateResult;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TechnicalEvaluationCreateRestMapper {
	TechnicalEvaluationCreateCommand toCommand(TechnicalEvaluationCreateRequest request);
	TechnicalEvaluationCreateResponse toResponse(TechnicalEvaluationCreateResult result);
}
