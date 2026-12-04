package ar.org.proyungas.application.layer.create;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import ar.org.proyungas.application.vectoriallayer.create.VectorialLayerCreateCommand;
import ar.org.proyungas.application.vectoriallayer.create.VectorialLayerCreateResult;
import ar.org.proyungas.application.vectoriallayer.create.VectorialLayerCreator;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@AllArgsConstructor
@Slf4j
public class LayerCreateDomainServiceImpl implements LayerCreateDomainService{
	
	private final VectorialLayerCreator vectorialLayerCreator;

	@Override
	public List<VectorialLayerCreateResult> perform(List<VectorialLayerCreateCommand> commands, HttpServletRequest request) {
        log.info("Start performing LayerCreateDomainServiceImpl with data: {}", commands);
        List<VectorialLayerCreateResult> results = new ArrayList<VectorialLayerCreateResult>();
        for (VectorialLayerCreateCommand vectorialLayerCreateCommand : commands) {
        	results.add(vectorialLayerCreator.perform(vectorialLayerCreateCommand, request));
		}
		return results;
	}

}
