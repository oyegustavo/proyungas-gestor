package ar.org.proyungas.application.evaluation.update;

import java.net.InetAddress;

import org.springframework.stereotype.Component;

import ar.org.proyungas.domain.models.AuditLog;
import ar.org.proyungas.domain.models.TechnicalEvaluation;
import ar.org.proyungas.domain.output.action.AuditLogOutputPort;
import ar.org.proyungas.domain.output.evaluation.TechnicalEvaluationUpdateOutputPort;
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
public class TechnicalEvaluationUpdateUseCase implements TechnicalEvaluationUpdater{

    private final TechnicalEvaluationUpdateMapper mapper;
    private final TechnicalEvaluationUpdateOutputPort outputPort;
    private final AuditLogOutputPort auditLogOutputPort;
    private final JsonSerializerUtils jsonSerializerUtils;
	
	@Override
	public void perform(TechnicalEvaluationUpdateCommand command, HttpServletRequest request) {
        log.info("Starting perform TechnicalEvaluationUpdateUseCase with data: {}", command);
        
        TechnicalEvaluation technicalEvaluation = mapper.toDomain(command);
        String previousJson = jsonSerializerUtils.toJson(technicalEvaluation);
        outputPort.perform(technicalEvaluation);
        InetAddress inetAddress = null;
        try {
        	inetAddress = InetAddress.getByName(request.getRemoteAddr());
		} catch (Exception e) {
			log.error("Inet Adrress Error", e);
			throw new InetAddressException(ErrorCode.INET_ADDRESS_ERROR);
		}
        
        AuditLog auditLog = AuditLog.builder()
                .username(CurrentUserUtils.getUsername(request))
                .actionType("UPDATED")
                .entityType("Technical Evaluation")
                .entityId(technicalEvaluation.getId())
                .previousState(previousJson)
                .newState(jsonSerializerUtils.toJson(technicalEvaluation))
                .clientIp(inetAddress)
                .userAgent(request.getHeader("User-Agent"))
                .build();

        auditLogOutputPort.perform(auditLog);
        
	}

}
