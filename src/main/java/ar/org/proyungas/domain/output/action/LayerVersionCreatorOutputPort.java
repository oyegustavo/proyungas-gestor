package ar.org.proyungas.domain.output.action;

import ar.org.proyungas.domain.models.LayerVersion;

public interface LayerVersionCreatorOutputPort {
	LayerVersion perform(LayerVersion domain);
}
