package ar.org.proyungas.domain.output.evaluation;

import ar.org.proyungas.domain.models.TechnicalEvaluation;

public interface TechnicalEvaluationUpdateOutputPort {
	TechnicalEvaluation perform(TechnicalEvaluation domain);
}
