package ar.org.proyungas.application.plantype.get.bycriteria;

import java.time.LocalDateTime;
import java.util.UUID;

import ar.org.proyungas.application.plantype.create.LayerTemplateResult;
import ar.org.proyungas.application.user.get.bycriteria.UserByCriteriaFinderResult;
import ar.org.proyungas.domain.models.LayerTemplate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class VectorialLayerByCriteriaFinderResult {
	UUID id;
	LayerTemplateResult templateLayer;
	String currentStatus;
	UserByCriteriaFinderResult technicianAssigned;
	String observation;
	LayerVersionByCriteriaFinderResult currentVersion;
	Boolean reinstatedFromOmitted;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
