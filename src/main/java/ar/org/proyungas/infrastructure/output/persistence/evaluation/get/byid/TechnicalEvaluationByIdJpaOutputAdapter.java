package ar.org.proyungas.infrastructure.output.persistence.evaluation.get.byid;

import java.util.UUID;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.domain.output.action.TechnicalEvaluationByIdFinderOutputPort;
import ar.org.proyungas.infrastructure.output.persistence.entities.TechnicalEvaluationEntity;
import ar.org.proyungas.infrastructure.output.persistence.evaluation.repository.TechnicalEvaluationRepository;
import ar.org.proyungas.shared.infrastructure.input.DatabaseConnectionException;
import ar.org.proyungas.shared.infrastructure.input.ErrorCode;
import ar.org.proyungas.shared.infrastructure.input.TechnicalEvaluationNotFoundException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@AllArgsConstructor
public class TechnicalEvaluationByIdJpaOutputAdapter implements TechnicalEvaluationByIdFinderOutputPort{

    private final TechnicalEvaluationByIdFinderAdapterMapper mapper;
    private final TechnicalEvaluationRepository repository;
	
	@Override
	public TechnicalEvaluation perform(UUID id) {
	       log.info("Start perform TechnicalEvaluationByIdJpaOutputAdapter with: {}", id);
	        
	        try {
	        	TechnicalEvaluationEntity entity = repository.findById(id).orElseThrow(
	                    () -> new TechnicalEvaluationNotFoundException(ErrorCode.TECHNICAL_EVALUATION_NOT_FOUND));
	            log.info("TechnicalEvaluationNotFoundException performed successfully with: {}", id);
	            return mapper.toDomain(entity);
	        } catch (DataAccessException e) {
	            log.error("Database connection error while performing TechnicalEvaluationNotFoundException with: {}", id, e);
	            throw new DatabaseConnectionException(ErrorCode.DATABASE_ERROR);
	        }
	}
	
}
