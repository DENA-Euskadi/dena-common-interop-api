package dena.api.common.annotations.messagetype.validation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import dena.api.common.interop.context.DN00InteropMessageType;

/**
 * AOP-based [message type] validation annotation
 *
 * Marks a REST endpoint as accepting ONE and ONLY ONE [message type]: the aspect
 * intercepts the method execution and checks the [context.message.type] of the received
 * [interop message] against the declared one, REJECTING the request with an HTTP 400
 * when they do NOT match
 *
 * Usage:
 * <pre>
 * {@code
 * @DN00ValidatedMessageType(expectedMessageType = DN00InteropMessageType.CLIENT_RETRIEVE_REQ)
 * public ResponseEntity<DN00ClientInstallmentDataRetrieveResponseMesssage> retrieveData(@RequestBody final DN00ClientInstallmentDataRetrieveRequestMessage denaRequest) {
 *     // Method implementation
 * }
 * }
 * </pre>
 *
 * BEWARE! do NOT annotate a method that does NOT receive an [interop message] (ie endpoints
 * 		   taking ONLY a @PathVariable): there would be nothing to validate and the aspect
 * 		   would REJECT every single request with an HTTP 400
 *
 * BEWARE! the declared [message type] ALSO drives the RESPONSE: the outbound advice asks the
 * 		   enum for its paired response at {@link DN00InteropMessageType#responseType()} and
 * 		   tags the response with it (nothing is forced when there is NO pair declared)
 */
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface DN00ValidatedMessageType {
	/**
	 * The ONLY [message type] accepted at the annotated endpoint
	 * @return the expected [message type]
	 */
	DN00InteropMessageType expectedMessageType();
}
