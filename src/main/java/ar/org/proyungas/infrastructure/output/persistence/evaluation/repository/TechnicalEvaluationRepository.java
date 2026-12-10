package ar.org.proyungas.infrastructure.output.persistence.evaluation.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import ar.org.proyungas.infrastructure.output.persistence.entities.TechnicalEvaluationEntity;

public interface TechnicalEvaluationRepository extends JpaRepository<TechnicalEvaluationEntity, UUID>{

}
