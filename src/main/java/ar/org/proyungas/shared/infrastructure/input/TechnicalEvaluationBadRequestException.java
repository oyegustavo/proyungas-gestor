package ar.org.proyungas.shared.infrastructure.input;

public class TechnicalEvaluationBadRequestException extends GenericException{
	public TechnicalEvaluationBadRequestException(ErrorCode errorCode) {
		super(errorCode);
	}

}
