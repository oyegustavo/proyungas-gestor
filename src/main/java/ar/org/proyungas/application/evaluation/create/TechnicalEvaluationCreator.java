package ar.org.proyungas.application.evaluation.create;

import jakarta.servlet.http.HttpServletRequest;

public interface TechnicalEvaluationCreator {
	TechnicalEvaluationCreateResult perform(TechnicalEvaluationCreateCommand command, HttpServletRequest request);
}
