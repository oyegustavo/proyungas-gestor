package ar.org.proyungas.application.layer.update;

import java.util.List;
import java.util.UUID;

import ar.org.proyungas.application.vectoriallayer.update.VectorialLayerUpdateCommand;
import jakarta.servlet.http.HttpServletRequest;

public interface LayerUpdateDomainService {
	void perform(List<VectorialLayerUpdateCommand>commands, UUID id,  HttpServletRequest request);
}
