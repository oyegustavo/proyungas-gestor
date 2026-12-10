package ar.org.proyungas.domain.output.evaluation;

import ar.org.proyungas.domain.models.TechnicalEvaluation;

public interface TechnicalEvaluationCreateOutputPort {
	TechnicalEvaluation perform(TechnicalEvaluation domain);
}
