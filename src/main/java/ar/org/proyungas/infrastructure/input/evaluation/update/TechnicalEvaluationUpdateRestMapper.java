package ar.org.proyungas.infrastructure.input.evaluation.update;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.application.evaluation.update.TechnicalEvaluationUpdateCommand;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TechnicalEvaluationUpdateRestMapper {
	TechnicalEvaluationUpdateCommand toCommand(TechnicalEvaluationUpdateRequest request);
}
