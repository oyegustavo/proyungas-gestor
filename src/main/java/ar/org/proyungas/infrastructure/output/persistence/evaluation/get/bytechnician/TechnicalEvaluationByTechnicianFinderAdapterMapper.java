package ar.org.proyungas.infrastructure.output.persistence.evaluation.get.bytechnician;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.domain.models.VectorialLayer;
import ar.org.proyungas.infrastructure.output.persistence.entities.TechnicalEvaluationEntity;
import ar.org.proyungas.infrastructure.output.persistence.entities.VectorialLayerEntity;

@Mapper(componentModel = "spring")
public interface TechnicalEvaluationByTechnicianFinderAdapterMapper {
    @Mapping(
            target = "layer",
            expression = "java(toVectorialLayer(entity.getLayer()))"
        )
        TechnicalEvaluation toDomain(TechnicalEvaluationEntity entity);

        @Mapping(target = "action", ignore = true)
        @Mapping(target = "versions", ignore = true)
        @Mapping(target = "currentVersion", ignore = true)
        VectorialLayer toVectorialLayer(VectorialLayerEntity entity);
        
        List<TechnicalEvaluation> toDomain(List<TechnicalEvaluationEntity> entities);
}
