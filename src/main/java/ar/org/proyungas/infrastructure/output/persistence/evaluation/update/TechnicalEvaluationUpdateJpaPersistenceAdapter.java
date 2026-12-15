package ar.org.proyungas.infrastructure.output.persistence.evaluation.update;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.domain.output.evaluation.TechnicalEvaluationUpdateOutputPort;
import ar.org.proyungas.infrastructure.output.persistence.entities.TechnicalEvaluationEntity;
import ar.org.proyungas.infrastructure.output.persistence.evaluation.create.TechnicalEvaluationJpaMapper;
import ar.org.proyungas.infrastructure.output.persistence.evaluation.repository.TechnicalEvaluationRepository;
import ar.org.proyungas.shared.infrastructure.input.DatabaseConnectionException;
import ar.org.proyungas.shared.infrastructure.input.ErrorCode;
import ar.org.proyungas.shared.infrastructure.input.TechnicalEvaluationBadRequestException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@AllArgsConstructor
public class TechnicalEvaluationUpdateJpaPersistenceAdapter implements TechnicalEvaluationUpdateOutputPort{

	private final TechnicalEvaluationRepository repository;
	private final TechnicalEvaluationJpaMapper mapper;
	
	@Override
	public TechnicalEvaluation perform(TechnicalEvaluation domain) {
        log.info("Starting perform TechnicalEvaluationUpdateJpaPersistenceAdapter with data: {}", domain);
        try {
        	TechnicalEvaluationEntity entity = mapper.toEntity(domain);
        	repository.save(entity);
        	return mapper.toDomain(entity);
        } catch (DataIntegrityViolationException e) {
            log.error("DataIntegrityViolationException while performing TechnicalEvaluationCreateJpaPersistenceAdapter with data {}", domain, e);
            throw new TechnicalEvaluationBadRequestException(ErrorCode.TECHNICAL_EVALUATION_BAD_REQUEST);
        } catch (DataAccessException e) {
            log.error("DataAccessException while performing TechnicalEvaluationCreateJpaPersistenceAdapter with data {}", domain, e);
            throw new DatabaseConnectionException(ErrorCode.DATABASE_ERROR);
        }
	}

}
