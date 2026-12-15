package ar.org.proyungas.shared.infrastructure.input;

public class LayerVersionBadRequestException extends GenericException{
	public LayerVersionBadRequestException(ErrorCode errorCode) {
		super(errorCode);
	}

}
