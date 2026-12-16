package ar.org.proyungas.domain.output.evaluation;

import java.util.List;

import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.shared.infrastructure.utils.Filter;
import ar.org.proyungas.shared.infrastructure.utils.PageDomain;

public interface TechnicalEvaluationByCriteriaFinderOutputPort {
	 PageDomain<TechnicalEvaluation> perform(Integer page, Integer size, List<Filter> filters);
}
