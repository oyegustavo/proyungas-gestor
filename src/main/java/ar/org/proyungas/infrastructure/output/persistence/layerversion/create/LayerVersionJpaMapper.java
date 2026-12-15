package ar.org.proyungas.infrastructure.output.persistence.layerversion.create;

import org.mapstruct.Mapper;

import ar.org.proyungas.domain.models.LayerVersion;
import ar.org.proyungas.infrastructure.output.persistence.entities.LayerVersionEntity;

@Mapper(componentModel = "spring")
public interface LayerVersionJpaMapper {
    LayerVersionEntity toEntity(LayerVersion domain);
    LayerVersion toDomain(LayerVersionEntity entity);
}
