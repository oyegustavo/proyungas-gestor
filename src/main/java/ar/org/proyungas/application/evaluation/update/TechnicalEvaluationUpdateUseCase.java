package ar.org.proyungas.application.evaluation.update;

import java.net.InetAddress;

import org.springframework.stereotype.Component;

import ar.org.proyungas.domain.models.AuditLog;
import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.domain.models.User;
import ar.org.proyungas.domain.models.VectorialLayer;
import ar.org.proyungas.domain.output.action.AuditLogOutputPort;
import ar.org.proyungas.domain.output.action.TechnicalEvaluationByIdFinderOutputPort;
import ar.org.proyungas.domain.output.action.VectorialLayerByIdFinderOutputPort;
import ar.org.proyungas.domain.output.evaluation.TechnicalEvaluationUpdateOutputPort;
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
public class TechnicalEvaluationUpdateUseCase
        implements TechnicalEvaluationUpdater {

    private final TechnicalEvaluationUpdateOutputPort outputPort;
    private final TechnicalEvaluationByIdFinderOutputPort technicalEvaluationByIdFinderOutputPort;

    private final VectorialLayerByIdFinderOutputPort vectorialLayerByIdFinderOutputPort;
    private final UserByIdFinderOutputPort userByIdFinderOutputPort;

    private final AuditLogOutputPort auditLogOutputPort;
    private final JsonSerializerUtils jsonSerializerUtils;

    @Override
    public void perform(
            TechnicalEvaluationUpdateCommand command,
            HttpServletRequest request) {

        log.info(
                "Starting perform TechnicalEvaluationUpdateUseCase with data: {}",
                command);

        TechnicalEvaluation currentTechnicalEvaluation =
                technicalEvaluationByIdFinderOutputPort.perform(
                        command.getId());

        String previousState =
                jsonSerializerUtils.toJson(
                        currentTechnicalEvaluation);

        User technician =
                userByIdFinderOutputPort.peform(
                        command.getTechnician().getId());

        VectorialLayer vectorialLayer =
                vectorialLayerByIdFinderOutputPort.perform(
                        command.getLayer().getId());

        TechnicalEvaluation technicalEvaluation =
                currentTechnicalEvaluation
                        .withTechnician(technician)
                        .withLayer(vectorialLayer)
                        .withResult(command.getResult())
                        .withObservation(command.getObservation());

        TechnicalEvaluation updated =
                outputPort.perform(technicalEvaluation);

        createAuditLog(
                previousState,
                updated,
                request);

        log.info(
                "TechnicalEvaluation updated successfully. id={}",
                updated.getId());
    }

    private void createAuditLog(
            String previousState,
            TechnicalEvaluation technicalEvaluation,
            HttpServletRequest request) {

        AuditLog auditLog = AuditLog.builder()
                .username(CurrentUserUtils.getUsername(request))
                .actionType("UPDATED")
                .entityType("Technical Evaluation")
                .entityId(technicalEvaluation.getId())
                .previousState(previousState)
                .newState(
                        jsonSerializerUtils.toJson(
                                technicalEvaluation))
                .clientIp(resolveClientIp(request))
                .userAgent(request.getHeader("User-Agent"))
                .build();

        auditLogOutputPort.perform(auditLog);
    }

    private InetAddress resolveClientIp(
            HttpServletRequest request) {

        String clientIp =
                request.getHeader("X-Forwarded-For");

        if (clientIp != null && !clientIp.isBlank()) {
            clientIp = clientIp.split(",")[0].trim();
        } else {
            clientIp = request.getRemoteAddr();
        }

        try {
            return InetAddress.getByName(clientIp);
        } catch (Exception e) {
            log.error(
                    "Error resolving client IP: {}",
                    clientIp,
                    e);

            throw new InetAddressException(
                    ErrorCode.INET_ADDRESS_ERROR);
        }
    }
}

