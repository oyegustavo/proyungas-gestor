package ar.org.proyungas.infrastructure.output.persistence.vectoriallayer.get.byid;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import ar.org.proyungas.domain.models.VectorialLayer;
import ar.org.proyungas.infrastructure.output.persistence.entities.VectorialLayerEntity;

@Mapper(componentModel = "spring")
public interface VectorialLayerByIdFinderAdapterMapper {
    @Mapping(target = "action", ignore = true)
    @Mapping(target = "versions", ignore = true)
    @Mapping(target = "currentVersion", ignore = true)
    VectorialLayer toDomain(VectorialLayerEntity entity);
}