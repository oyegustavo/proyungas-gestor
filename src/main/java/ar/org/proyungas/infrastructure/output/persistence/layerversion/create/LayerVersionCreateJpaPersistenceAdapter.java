package ar.org.proyungas.infrastructure.output.persistence.layerversion.create;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

import ar.org.proyungas.domain.models.LayerVersion;
import ar.org.proyungas.domain.output.action.LayerVersionCreatorOutputPort;
import ar.org.proyungas.infrastructure.output.persistence.layerversion.repository.LayerVersionRepository;
import ar.org.proyungas.shared.infrastructure.input.DatabaseConnectionException;
import ar.org.proyungas.shared.infrastructure.input.ErrorCode;
import ar.org.proyungas.shared.infrastructure.input.LayerVersionBadRequestException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@AllArgsConstructor
public class LayerVersionCreateJpaPersistenceAdapter implements LayerVersionCreatorOutputPort{

    private final LayerVersionJpaMapper mapper;
    private final LayerVersionRepository repository;
	
	@Override
	public LayerVersion perform(LayerVersion domain) {
        log.info("Starting perform LayerVersionCreateJpaPersistenceAdapter with data: {}", domain);
        try {
        	return mapper.toDomain(repository.save(mapper.toEntity(domain)));
        } catch (DataIntegrityViolationException e) {
            log.error("DataIntegrityViolationException while performing LayerVersionCreateJpaPersistenceAdapter with data {}", domain, e);
            throw new LayerVersionBadRequestException(ErrorCode.INVALID_LAYER_VERSION_ERROR);
        } catch (DataAccessException e) {
            log.error("DataAccessException while performing LayerVersionCreateJpaPersistenceAdapter with data {}", domain, e);
            throw new DatabaseConnectionException(ErrorCode.DATABASE_ERROR);
        }
	}

}
