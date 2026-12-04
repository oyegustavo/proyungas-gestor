package ar.org.proyungas.application.action.update;

import java.net.InetAddress;

import org.springframework.stereotype.Component;

import ar.org.proyungas.domain.models.Action;
import ar.org.proyungas.domain.models.AuditLog;
import ar.org.proyungas.domain.models.User;
import ar.org.proyungas.domain.output.action.ActionByActionNumberOutputPort;
import ar.org.proyungas.domain.output.action.ActionUpdateOutputPort;
import ar.org.proyungas.domain.output.action.AuditLogOutputPort;
import ar.org.proyungas.domain.output.user.UserByIdFinderOutputPort;
import ar.org.proyungas.shared.infrastructure.input.ErrorCode;
import ar.org.proyungas.shared.infrastructure.input.ForbiddenActionApplicantException;
import ar.org.proyungas.shared.infrastructure.input.InetAddressException;
import ar.org.proyungas.shared.infrastructure.utils.CurrentUserUtils;
import ar.org.proyungas.shared.infrastructure.utils.JsonSerializerUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@AllArgsConstructor
@Slf4j
@Transactional
public class ActionUpdateUseCase implements ActionUpdater{

    private final ActionUpdateOutputPort actionUpdateOutputPort;
    private final ActionByActionNumberOutputPort actionByActionNumberFinderOutputPort;
    private final AuditLogOutputPort auditLogOutputPort;
    private final UserByIdFinderOutputPort userByIdFinderOutputPort;
    private final JsonSerializerUtils jsonSerializerUtils;
	
	@Override
	public void perform(ActionUpdateCommand command, String actionNumber, HttpServletRequest request) {
        log.info("Start performing ActionUpdateUseCase with data: {}", command);
        
        Action existingAction = actionByActionNumberFinderOutputPort.perform(actionNumber);
        Action updatedAction = buildAction(command, existingAction);
        
        if (!CurrentUserUtils.getUsername(request).equals(existingAction.getApplicant().getUsername())) {
			log.error("ERROR - this action belongs to another applicant");
			throw new ForbiddenActionApplicantException(ErrorCode.FORBIDDEN_ACTION_APPLICANT);
		}
        
        actionUpdateOutputPort.perform(buildAction(command, existingAction));
        
        String previousJson = jsonSerializerUtils.toJson(existingAction);
        String newJson = jsonSerializerUtils.toJson(updatedAction);
        InetAddress inetAddress = null;
        try {
        	inetAddress = InetAddress.getByName(request.getRemoteAddr());
		} catch (Exception e) {
			log.error("Inet Adrress Error", e);
			throw new InetAddressException(ErrorCode.INET_ADDRESS_ERROR);
		}
        
        AuditLog auditLog = AuditLog.builder()
                .username(CurrentUserUtils.getUsername(request))
                .actionType("UPDATE")
                .entityType("Action")
                .entityId(existingAction.getId())
                .previousState(previousJson)
                .newState(newJson)
                .clientIp(inetAddress)
                .userAgent(request.getHeader("User-Agent"))
                .build();

        auditLogOutputPort.perform(auditLog);
	}
	
	private Action buildAction(ActionUpdateCommand command, Action existingAction) {
		
		User applicant = userByIdFinderOutputPort.peform(command.getApplicantId());
		User uploadedBy = userByIdFinderOutputPort.peform(command.getUploadedById());
		
	    return existingAction
	        .withApplicant(applicant)
	        .withDerivativeStatus(command.getDerivativeStatus())
	        .withUploadedBy(uploadedBy);
	}
}
