package ar.org.proyungas.application.evaluation.get.bycriteria;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.domain.output.evaluation.TechnicalEvaluationByCriteriaFinderOutputPort;
import ar.org.proyungas.shared.infrastructure.utils.Filter;
import ar.org.proyungas.shared.infrastructure.utils.FilterBuilder;
import ar.org.proyungas.shared.infrastructure.utils.FilterUtils;
import ar.org.proyungas.shared.infrastructure.utils.PageDomain;
import ar.org.proyungas.shared.infrastructure.utils.PageResult;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TechnicalEvaluationByCriteriaFinderUseCase implements TechnicalEvaluationByCriteriaFinder{

    private final TechnicalEvaluationByCriteriaFinderOutputPort outputPort;
    private final TechnicalEvaluationByCriteriaFinderMapper mapper;

    private static final List<String> ALLOWED_FILTERS =
            Collections.unmodifiableList(Arrays.asList("technician", "result"));

	@Override
	public PageResult<TechnicalEvaluationByCriteriaFinderResult> perform(
			TechnicalEvaluationByCriteriaFinderQuery query) {
        FilterUtils.validateFiltersMap(query.getFilters(), ALLOWED_FILTERS);

        List<Filter> filters = new FilterBuilder().build(query.getFilters());

        PageDomain<TechnicalEvaluation> userPage = outputPort.perform(query.getPage(), query.getSize(), filters);

        return mapper.toResult(userPage);
	}
}
