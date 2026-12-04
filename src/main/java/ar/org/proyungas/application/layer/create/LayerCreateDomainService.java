package ar.org.proyungas.application.layer.create;

import java.util.List;

import ar.org.proyungas.application.vectoriallayer.create.VectorialLayerCreateCommand;
import ar.org.proyungas.application.vectoriallayer.create.VectorialLayerCreateResult;
import jakarta.servlet.http.HttpServletRequest;

public interface LayerCreateDomainService {
	List<VectorialLayerCreateResult> perform(List<VectorialLayerCreateCommand> commands, HttpServletRequest request);
}
