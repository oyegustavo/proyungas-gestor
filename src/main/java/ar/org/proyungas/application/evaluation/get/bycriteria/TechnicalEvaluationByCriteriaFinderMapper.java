package ar.org.proyungas.application.evaluation.get.bycriteria;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.shared.infrastructure.utils.PageDomain;
import ar.org.proyungas.shared.infrastructure.utils.PageResult;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TechnicalEvaluationByCriteriaFinderMapper {
	TechnicalEvaluationByCriteriaFinderResult toResult(TechnicalEvaluation domain);
	PageResult<TechnicalEvaluationByCriteriaFinderResult> toResult(PageDomain<TechnicalEvaluation> domain);
}
