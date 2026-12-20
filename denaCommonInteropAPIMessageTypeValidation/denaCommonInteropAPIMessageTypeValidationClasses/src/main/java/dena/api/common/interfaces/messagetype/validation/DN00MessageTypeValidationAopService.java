package dena.api.common.interfaces.messagetype.validation;

import r01f.services.interfaces.ExposedServiceInterface;

import org.aspectj.lang.ProceedingJoinPoint;

import dena.api.common.annotations.messagetype.validation.DN00ValidatedMessageType;

@ExposedServiceInterface
public interface DN00MessageTypeValidationAopService
		 extends DN00IsServiceInterfaceForMessageTypeValidation {

	/**
	 * Validates the [interop message] received at a method annotated with
	 * {@link DN00ValidatedMessageType} and, if it is valid, proceeds with the
	 * method execution
	 * @param joinPoint the intercepted method execution
	 * @param validatedMessageType the annotation declaring the expected [message type]
	 * @return the annotated method returned object
	 * @throws Throwable if the method execution fails
	 * 		   ... or a [ResponseStatusException] with an HTTP 400 if the received
	 * 		   [interop message] is NOT valid (the method is NOT executed)
	 */
	Object validateMessageType(final ProceedingJoinPoint joinPoint,
							   final DN00ValidatedMessageType validatedMessageType) throws Throwable;
}
