package ar.org.proyungas.infrastructure.output.persistence.evaluation.get.bytechnician;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.domain.models.User;
import ar.org.proyungas.domain.output.action.TechnicalEvaluationByTechnicianFinderOutputPort;
import ar.org.proyungas.infrastructure.output.persistence.entities.TechnicalEvaluationEntity;
import ar.org.proyungas.infrastructure.output.persistence.evaluation.repository.TechnicalEvaluationRepository;
import ar.org.proyungas.infrastructure.output.persistence.user.create.UserPersistenceMapper;
import ar.org.proyungas.shared.infrastructure.input.DatabaseConnectionException;
import ar.org.proyungas.shared.infrastructure.input.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@AllArgsConstructor
public class TechnicalEvaluationByTechnicianJpaOutputAdapter
		implements TechnicalEvaluationByTechnicianFinderOutputPort {

	private final TechnicalEvaluationByTechnicianFinderAdapterMapper mapper;
	private final TechnicalEvaluationRepository repository;
	private final UserPersistenceMapper userMapper;

	@Override
	public List<TechnicalEvaluation> perform(User technician) {
		log.info("Start perform TechnicalEvaluationByTechnicianJpaOutputAdapter with: {}", technician);
		try {
			List<TechnicalEvaluationEntity> entities = repository.findByTechnician(userMapper.toEntity(technician));
			return mapper.toDomain(entities);
		} catch (DataAccessException e) {
			log.error("Database connection error while performing TechnicalEvaluationNotFoundException with: {}", technician,
					e);
			throw new DatabaseConnectionException(ErrorCode.DATABASE_ERROR);
		}
	}

}
