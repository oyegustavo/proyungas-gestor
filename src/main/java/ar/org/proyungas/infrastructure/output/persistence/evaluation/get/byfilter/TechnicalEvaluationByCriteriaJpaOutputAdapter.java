package ar.org.proyungas.infrastructure.output.persistence.evaluation.get.byfilter;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.InvalidDataAccessApiUsageException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.domain.output.evaluation.TechnicalEvaluationByCriteriaFinderOutputPort;
import ar.org.proyungas.infrastructure.output.persistence.entities.TechnicalEvaluationEntity;
import ar.org.proyungas.infrastructure.output.persistence.evaluation.repository.TechnicalEvaluationRepository;
import ar.org.proyungas.shared.infrastructure.input.DatabaseConnectionException;
import ar.org.proyungas.shared.infrastructure.input.ErrorCode;
import ar.org.proyungas.shared.infrastructure.input.InvalidFilterException;
import ar.org.proyungas.shared.infrastructure.utils.Filter;
import ar.org.proyungas.shared.infrastructure.utils.JpaFilter;
import ar.org.proyungas.shared.infrastructure.utils.JpaTechnicalEvaluationFilterBuilder;
import ar.org.proyungas.shared.infrastructure.utils.PageDomain;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class TechnicalEvaluationByCriteriaJpaOutputAdapter implements TechnicalEvaluationByCriteriaFinderOutputPort{

    private final TechnicalEvaluationRepository repository;
    private final TechnicalEvaluationByCriteriaJpaMapper mapper;
    private static final String DEFAULT_ORDER_COLUMN = "createdAt";
	
	@Override
	public PageDomain<TechnicalEvaluation> perform(Integer page, Integer size, List<Filter> filters) {
	     try {
	            log.info("Searching Technical Evaluation by filters {}, page {} and size {}", filters, page, size);

	            List<JpaFilter> jpaFilters = buildJpaFilters(filters);
	            Specification<TechnicalEvaluationEntity> specification = getFiltersSpecification(jpaFilters);
	            Page<TechnicalEvaluationEntity> pageEntity = repository.findAll(
	            	    specification,
	            	    PageRequest.of(page - 1, size, buildSort())
	            	);

	            return PageDomain.<TechnicalEvaluation>builder()
	                    .content(pageEntity.getContent().stream().map(mapper::toDomain).collect(Collectors.toList()))
	                    .number(pageEntity.getNumber())
	                    .size(pageEntity.getSize())
	                    .totalPages(pageEntity.getTotalPages())
	                    .totalElements(pageEntity.getTotalElements())
	                    .build();
	        } catch (InvalidDataAccessApiUsageException ex) {
	            log.error("Error on data type usage on database", ex);
	            throw new InvalidFilterException(ErrorCode.INVALID_FILTER);
	        } catch (DataAccessException ex) {
	            log.error("Error executing query to database", ex);
	            throw new DatabaseConnectionException(ErrorCode.DATABASE_ERROR);
	        }
	}
	
	 private List<JpaFilter> buildJpaFilters(List<Filter> filters) {
		 JpaTechnicalEvaluationFilterBuilder builder = new JpaTechnicalEvaluationFilterBuilder();

	        return filters.stream().map(builder::build)
	                .collect(Collectors.toList());
	    }
		
		
	    private Specification<TechnicalEvaluationEntity> getFiltersSpecification(List<JpaFilter> filters) {
	        if (filters.isEmpty()) return null;

	        Specification<TechnicalEvaluationEntity> specification = filters.get(0).getSpecification();
	        filters.remove(0);

	        for (JpaFilter filter : filters) {
	            specification = specification.and(filter.getSpecification());
	        }

	        return specification;
	    }


	    private Sort buildSort() {
	        return Sort.by(Sort.Direction.ASC, DEFAULT_ORDER_COLUMN);
	    }

}
