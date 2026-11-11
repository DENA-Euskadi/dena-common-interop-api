package dena.api.messagetype.validation;

import java.util.Map;

import dena.api.interfaces.messagetype.validation.DN00MessageTypeValidationAopService;
import dena.common.internal.DN00AppCodes;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.inject.Provider;
import jakarta.inject.Singleton;
import lombok.Getter;
import lombok.experimental.Accessors;
import r01f.model.annotations.ModelObjectsMarshaller;
import r01f.model.security.context.SecurityContext;
import r01f.objectstreamer.Marshaller;
import r01f.services.api.ClientAPIImplBase;
import r01f.services.interfaces.ServiceInterface;

/**
 * Client implementation of the [message type] validation api
 */
@Singleton
@Accessors(prefix="_")
public class DN00ClientAPIForMessageTypeValidation
	 extends ClientAPIImplBase {
/////////////////////////////////////////////////////////////////////////////////////////
//	DELEGATES
/////////////////////////////////////////////////////////////////////////////////////////
	@Getter final DN00ClientAPIDelegateForMessageTypeValidationAopServices _forMessageTypeValidationAop;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR
/////////////////////////////////////////////////////////////////////////////////////////
	@Inject
	@SuppressWarnings("rawtypes")
	public DN00ClientAPIForMessageTypeValidation(										final Provider<SecurityContext> securityContextProvider,
												 @ModelObjectsMarshaller				final Marshaller modelObjectsMarshaller,
												 @Named(DN00AppCodes.API_APPCODE_STR)	final Map<Class,ServiceInterface> srvcIfaceMappings) {
		super(securityContextProvider,
			  modelObjectsMarshaller,
			  srvcIfaceMappings);

		_forMessageTypeValidationAop = new DN00ClientAPIDelegateForMessageTypeValidationAopServices(securityContextProvider,
																									modelObjectsMarshaller,
																									this.getServiceInterfaceCoreImplOrProxy(DN00MessageTypeValidationAopService.class));
	}
}
