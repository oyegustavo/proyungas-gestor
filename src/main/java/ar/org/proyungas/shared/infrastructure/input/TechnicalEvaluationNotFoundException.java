package ar.org.proyungas.shared.infrastructure.input;

public class TechnicalEvaluationNotFoundException extends GenericException{
	public TechnicalEvaluationNotFoundException(ErrorCode errorCode) {
		super(errorCode);
	}

}
