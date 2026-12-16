package ar.org.proyungas.infrastructure.input.evaluation.getbycriteria;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.application.evaluation.get.bycriteria.TechnicalEvaluationByCriteriaFinderResult;
import ar.org.proyungas.shared.infrastructure.utils.PageResult;

@Mapper(componentModel = "spring",
unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TechnicalEvaluationByCriteriaGetMapper {
    PageResult<TechnicalEvaluationByCriteriaGetResponse> toResponse(PageResult<TechnicalEvaluationByCriteriaFinderResult> results);
}
