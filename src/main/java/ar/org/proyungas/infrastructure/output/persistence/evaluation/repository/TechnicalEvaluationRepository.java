package ar.org.proyungas.infrastructure.output.persistence.evaluation.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;

import ar.org.proyungas.infrastructure.output.persistence.entities.TechnicalEvaluationEntity;
import ar.org.proyungas.infrastructure.output.persistence.entities.UserEntity;

public interface TechnicalEvaluationRepository extends JpaRepository<TechnicalEvaluationEntity, UUID>{
	List<TechnicalEvaluationEntity> findByTechnician(UserEntity technician);
	
    Page<TechnicalEvaluationEntity> findAll(Specification<TechnicalEvaluationEntity> specification, Pageable pageable);
    
}
