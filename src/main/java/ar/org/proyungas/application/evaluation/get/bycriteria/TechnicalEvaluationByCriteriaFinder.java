package ar.org.proyungas.application.evaluation.get.bycriteria;

import ar.org.proyungas.shared.infrastructure.utils.PageResult;

public interface TechnicalEvaluationByCriteriaFinder {
	  PageResult<TechnicalEvaluationByCriteriaFinderResult> perform(TechnicalEvaluationByCriteriaFinderQuery query);
}
