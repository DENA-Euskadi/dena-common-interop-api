package dena.api.common.messagetype.validation;

import org.aspectj.lang.ProceedingJoinPoint;

import dena.api.common.annotations.messagetype.validation.DN00ValidatedMessageType;
import dena.api.common.interfaces.messagetype.validation.DN00MessageTypeValidationAopService;
import jakarta.inject.Provider;
import r01f.model.security.context.SecurityContext;
import r01f.objectstreamer.Marshaller;
import r01f.services.api.delegates.ClientAPIServiceDelegateBase;

/**
 * Client API delegate for the [message type] validation AOP services
 *
 * BEWARE! the aspect does NOT go through this delegate: it is woven by Spring AOP and calls
 * 		   the CORE service directly. This delegate exists so the validation can ALSO be
 * 		   invoked as a regular service through the client api
 */
public class DN00ClientAPIDelegateForMessageTypeValidationAopServices
	 extends ClientAPIServiceDelegateBase<DN00MessageTypeValidationAopService> {
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR
/////////////////////////////////////////////////////////////////////////////////////////
	public DN00ClientAPIDelegateForMessageTypeValidationAopServices(final Provider<SecurityContext> securityContextProvider,
																	final Marshaller marshaller,
																	final DN00MessageTypeValidationAopService messageTypeValidationAopService) {
		super(securityContextProvider,
			  marshaller,
			  messageTypeValidationAopService);
	}
/////////////////////////////////////////////////////////////////////////////////////////
//	SERVICES
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * Validates the [interop message] received at a method annotated with
	 * {@link DN00ValidatedMessageType} and, if it is valid, proceeds with the method execution
	 * @param joinPoint the intercepted method execution
	 * @param validatedMessageType the annotation declaring the expected [message type]
	 * @return the annotated method returned object
	 * @throws Throwable if the method execution fails
	 * 		   ... or a [ResponseStatusException] with an HTTP 400 if the received
	 * 		   [interop message] is NOT valid (the method is NOT executed)
	 */
	public Object validateMessageType(final ProceedingJoinPoint joinPoint,
									  final DN00ValidatedMessageType validatedMessageType) throws Throwable {
		return this.getServiceProxy()
				   .validateMessageType(joinPoint,
										validatedMessageType);
	}
}
