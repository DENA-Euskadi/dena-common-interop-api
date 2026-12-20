package dena.api.bootstrap.spring.messagetype.validation;

import java.util.Map;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dena.api.common.interfaces.messagetype.validation.DN00IsServiceInterfaceForMessageTypeValidation;
import dena.api.common.messagetype.validation.DN00ClientAPIForMessageTypeValidation;
import jakarta.inject.Provider;
import r01f.model.security.context.SecurityContext;
import r01f.objectstreamer.Marshaller;
import r01f.services.bootstrap.api.spring.APISpringBeanFinder;
import r01f.services.interfaces.ServiceInterface;
import r01f.spring.IsSpringConfiguration;

/**
 * Spring bootstrap of the [message type] validation API: builds the client api locating
 * the CORE implementations through the {@link DN00IsServiceInterfaceForMessageTypeValidation}
 * marker interface
 *
 * BEWARE! this configuration MUST be registered at the {@code @ComponentScan} of every
 * 		   application having endpoints annotated with {@code @DN00ValidatedMessageType}
 */
@Configuration
public class DN00APISpringBootstrapConfigurationForMessageTypeValidation
  implements IsSpringConfiguration {
/////////////////////////////////////////////////////////////////////////////////////////
//	API
/////////////////////////////////////////////////////////////////////////////////////////
	@Bean @SuppressWarnings("rawtypes")
	public DN00ClientAPIForMessageTypeValidation messageTypeValidationAPI(final ApplicationContext springContext) {
		// [1] - marshaller
		Marshaller modelObjectsMarshaller = APISpringBeanFinder.findMarshallerAt(springContext);

		// [2] - find the service interface mappings for the base service interface
		Map<Class,ServiceInterface> srvcIfaceMappings = APISpringBeanFinder.serviceInterfaceCOREImplsFinderAt(springContext)
																		   .findServiceInterfaceCOREImplsOfBaseServiceInterface(DN00IsServiceInterfaceForMessageTypeValidation.class);
		// [3] - find the security context provider
		Provider<SecurityContext> securityContextProvider = APISpringBeanFinder.findSecurityContextProviderAt(springContext);

		return new DN00ClientAPIForMessageTypeValidation(securityContextProvider,
														 modelObjectsMarshaller,
														 srvcIfaceMappings);
	}
}
