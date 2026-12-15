package ar.org.proyungas.application.evaluation.create;

import java.net.InetAddress;

import org.springframework.stereotype.Component;

import ar.org.proyungas.application.vectoriallayer.create.LayerVersionCommand;
import ar.org.proyungas.domain.models.AuditLog;
import ar.org.proyungas.domain.models.LayerVersion;
import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.domain.models.User;
import ar.org.proyungas.domain.models.VectorialLayer;
import ar.org.proyungas.domain.output.action.AuditLogOutputPort;
import ar.org.proyungas.domain.output.action.LayerVersionCreatorOutputPort;
import ar.org.proyungas.domain.output.action.VectorialLayerByIdFinderOutputPort;
import ar.org.proyungas.domain.output.evaluation.TechnicalEvaluationCreateOutputPort;
import ar.org.proyungas.domain.output.user.UserByIdFinderOutputPort;
import ar.org.proyungas.shared.infrastructure.input.ErrorCode;
import ar.org.proyungas.shared.infrastructure.input.InetAddressException;
import ar.org.proyungas.shared.infrastructure.utils.CurrentUserUtils;
import ar.org.proyungas.shared.infrastructure.utils.JsonSerializerUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@AllArgsConstructor
@Slf4j
public class TechnicalEvaluationCreateUseCase implements TechnicalEvaluationCreator {

    private final TechnicalEvaluationCreateMapper mapper;
    private final TechnicalEvaluationCreateOutputPort technicalEvaluationCreateOutputPort;
    private final VectorialLayerByIdFinderOutputPort vectorialLayerByIdFinderOutputPort;
    private final UserByIdFinderOutputPort userByIdFinderOutputPort;
    private final LayerVersionCreatorOutputPort layerVersionCreatorOutputPort;
    private final AuditLogOutputPort auditLogOutputPort;
    private final LayerVersionCreateMapper layerVersionCreateMapper;
    private final JsonSerializerUtils jsonSerializerUtils;

    @Override
    public TechnicalEvaluationCreateResult perform(
            TechnicalEvaluationCreateCommand command,
            HttpServletRequest request) {

        log.info("Starting TechnicalEvaluation creation with command: {}", command);

        User technician =
                userByIdFinderOutputPort.peform(
                        command.getTechnician().getId());

        VectorialLayer vectorialLayer = vectorialLayerByIdFinderOutputPort.perform(command.getLayer().getId());

        LayerVersionCommand layerVersionCommand = command.getLayerVersion();
        User uploadedBy = userByIdFinderOutputPort.peform(layerVersionCommand.getUploadedById());
        LayerVersion layerVersion = layerVersionCreateMapper.toDomain(layerVersionCommand);
       
        layerVersion = layerVersion.withUploadedBy(uploadedBy)
        		.withLayer(vectorialLayer);
        LayerVersion savedLayerVersion = layerVersionCreatorOutputPort.perform(layerVersion);
        
        TechnicalEvaluation technicalEvaluation =
                mapper.toDomain(command)
                        .withTechnician(technician)
                        .withLayer(vectorialLayer)
                        .withLayerVersion(savedLayerVersion);

        technicalEvaluationCreateOutputPort.perform(technicalEvaluation);

        createAuditLog(technicalEvaluation, request);

        log.info(
                "TechnicalEvaluation created successfully. id={}",
                technicalEvaluation.getId());

        return mapper.toResult(technicalEvaluation);
    }

    private void createAuditLog(
            TechnicalEvaluation technicalEvaluation,
            HttpServletRequest request) {

        String newState =
                jsonSerializerUtils.toJson(technicalEvaluation);

        AuditLog auditLog = AuditLog.builder()
                .username(CurrentUserUtils.getUsername(request))
                .actionType("CREATED")
                .entityType("Technical Evaluation")
                .entityId(technicalEvaluation.getId())
                .previousState(null)
                .newState(newState)
                .clientIp(resolveClientIp(request))
                .userAgent(request.getHeader("User-Agent"))
                .build();

        auditLogOutputPort.perform(auditLog);
    }

    private InetAddress resolveClientIp(HttpServletRequest request) {

        String clientIp = request.getHeader("X-Forwarded-For");

        if (clientIp != null && !clientIp.isBlank()) {
            clientIp = clientIp.split(",")[0].trim();
        } else {
            clientIp = request.getRemoteAddr();
        }

        try {
            return InetAddress.getByName(clientIp);
        } catch (Exception e) {
            log.error("Error resolving client IP: {}", clientIp, e);
            throw new InetAddressException(
                    ErrorCode.INET_ADDRESS_ERROR);
        }
    }
}
