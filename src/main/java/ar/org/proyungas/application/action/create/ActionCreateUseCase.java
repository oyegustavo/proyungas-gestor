package ar.org.proyungas.application.action.create;

import java.net.InetAddress;

import org.springframework.stereotype.Component;

import ar.org.proyungas.domain.models.Action;
import ar.org.proyungas.domain.models.AuditLog;
import ar.org.proyungas.domain.output.action.ActionCreateOutputPort;
import ar.org.proyungas.domain.output.action.AuditLogOutputPort;
import ar.org.proyungas.shared.infrastructure.input.ErrorCode;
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
public class ActionCreateUseCase implements ActionCreator{
	
    private final ActionCreateMapper mapper;
    private final ActionCreateOutputPort outputPort;
    private final JsonSerializerUtils jsonSerializerUtils;
    private final AuditLogOutputPort auditLogOutputPort;

	@Override
	public ActionCreateResult perform(ActionCreateCommand command,  HttpServletRequest request) {
        log.info("Start performing ActionCreateUseCase with data: {}", command);
        
        Action action = outputPort.perform(mapper.toDomain(command));
        
        String newJson = jsonSerializerUtils.toJson(action);
        
        InetAddress inetAddress = null;
        try {
        	inetAddress = InetAddress.getByName(request.getRemoteAddr());
		} catch (Exception e) {
			log.error("Inet Adrress Error", e);
			throw new InetAddressException(ErrorCode.INET_ADDRESS_ERROR);
		}
        
        String username = CurrentUserUtils.getUsername(request);
        
        AuditLog auditLog = AuditLog.builder()
                .username(username)
                .actionType("CREATE")
                .entityType("Action")
                .entityId(action.getId())
                .previousState("")
                .newState(newJson)
                .clientIp(inetAddress)
                .userAgent(request.getHeader("User-Agent"))
                .build();

        auditLogOutputPort.perform(auditLog);

        return mapper.toResult(action);
	}

}
