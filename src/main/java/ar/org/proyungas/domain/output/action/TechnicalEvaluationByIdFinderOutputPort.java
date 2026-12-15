package ar.org.proyungas.domain.output.action;

import java.util.UUID;

import ar.org.proyungas.domain.models.TechnicalEvaluation;

public interface TechnicalEvaluationByIdFinderOutputPort {
	TechnicalEvaluation perform(UUID id);
}
