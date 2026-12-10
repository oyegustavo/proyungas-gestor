package ar.org.proyungas.domain.output.evaluation;

import ar.org.proyungas.domain.models.TechnicalEvaluation;

public interface TechnicalEvaluationUpdateOutputPort {
	void perform(TechnicalEvaluation domain);
}
