package ar.org.proyungas.infrastructure.output.persistence.evaluation.get.byfilter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.infrastructure.output.persistence.entities.TechnicalEvaluationEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TechnicalEvaluationByCriteriaJpaMapper {
	TechnicalEvaluationEntity toEntity(TechnicalEvaluation domain);
	TechnicalEvaluation toDomain(TechnicalEvaluationEntity entity);
}
