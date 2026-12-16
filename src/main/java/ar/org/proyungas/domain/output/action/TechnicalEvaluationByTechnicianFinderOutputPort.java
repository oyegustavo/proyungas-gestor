package ar.org.proyungas.domain.output.action;

import java.util.List;

import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.domain.models.User;

public interface TechnicalEvaluationByTechnicianFinderOutputPort {
	List<TechnicalEvaluation> perform(User technician);
}
