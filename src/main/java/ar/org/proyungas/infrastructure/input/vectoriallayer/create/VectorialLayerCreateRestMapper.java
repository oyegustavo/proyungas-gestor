package ar.org.proyungas.infrastructure.input.vectoriallayer.create;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.application.vectoriallayer.create.ActionCommand;
import ar.org.proyungas.application.vectoriallayer.create.VectorialLayerCreateCommand;
import ar.org.proyungas.application.vectoriallayer.create.VectorialLayerCreateResult;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VectorialLayerCreateRestMapper {

    VectorialLayerCreateCommand toCommand(VectorialLayerCreateRequest request);
    VectorialLayerCreateResponse toResponse(VectorialLayerCreateResult result);
    
    List<VectorialLayerCreateCommand> toCommand(List<VectorialLayerCreateRequest> requests);
    List<VectorialLayerCreateResponse> toResponse(List<VectorialLayerCreateResult> results);

    default LayerTemplateCreateCommand toCommand(LayerTemplateRequest request) {
        if (request == null) return null;
        return LayerTemplateCreateCommand.builder()
                .id(request.getId())
                .build();
    }

    default ActionCommand toCommand(ActionRequest request) {
        if (request == null) return null;
        return ActionCommand.builder()
                .id(request.getId())
                .build();
    }
}

