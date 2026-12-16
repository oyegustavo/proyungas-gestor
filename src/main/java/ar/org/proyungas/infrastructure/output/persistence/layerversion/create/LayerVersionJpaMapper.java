package ar.org.proyungas.infrastructure.output.persistence.layerversion.create;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.domain.models.LayerVersion;
import ar.org.proyungas.infrastructure.output.persistence.entities.LayerVersionEntity;

@Mapper(componentModel = "spring",
unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LayerVersionJpaMapper {
    LayerVersionEntity toEntity(LayerVersion domain);
    LayerVersion toDomain(LayerVersionEntity entity);
}
