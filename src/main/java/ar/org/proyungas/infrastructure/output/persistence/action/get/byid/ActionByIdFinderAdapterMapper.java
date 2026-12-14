package ar.org.proyungas.infrastructure.output.persistence.action.get.byid;

import java.util.Collections;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import ar.org.proyungas.domain.models.Action;
import ar.org.proyungas.domain.models.PlanType;
import ar.org.proyungas.infrastructure.output.persistence.entities.ActionEntity;
import ar.org.proyungas.infrastructure.output.persistence.entities.PlanTypeEntity;

@Mapper(
	    componentModel = "spring",
	    unmappedTargetPolicy = ReportingPolicy.IGNORE
	)
	public interface ActionByIdFinderAdapterMapper {

	    @Mapping(target = "planType", expression = "java(toPlanType(entity.getPlanType()))")
	    @Mapping(target = "vectorialLayers", ignore = true)
	    @Mapping(target = "emailNotifications", ignore = true)
	    Action toDomain(ActionEntity entity);

	    default PlanType toPlanType(PlanTypeEntity entity) {

	        if (entity == null) {
	            return null;
	        }

	        return PlanType.builder()
	                .id(entity.getId())
	                .code(entity.getCode())
	                .name(entity.getName())
	                .group(entity.getGroup())
	                .description(entity.getDescription())
	                .enabled(entity.getEnabled())
	                .createdAt(entity.getCreatedAt())
	                .updatedAt(entity.getUpdatedAt())
	                .dateFrom(entity.getDateFrom())
	                .dateTo(entity.getDateTo())

	                // IMPORTANT
	                .layers(Collections.emptyList())

	                .build();
	    }
	}