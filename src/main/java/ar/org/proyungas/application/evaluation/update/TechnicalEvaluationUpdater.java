package ar.org.proyungas.application.evaluation.update;

import jakarta.servlet.http.HttpServletRequest;

public interface TechnicalEvaluationUpdater {
	void perform(TechnicalEvaluationUpdateCommand command, HttpServletRequest request);
}
