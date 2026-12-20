package dena.api.common.interfaces.messagetype.validation;

import dena.api.common.interfaces.DN00IsDENAServiceInterface;

/**
 * Marker interface for EVERY service interface of the [message type] validation module
 *
 * The API bootstrap uses it to locate the CORE implementations
 * (see DN00APISpringBootstrapConfigurationForMessageTypeValidation)
 */
public interface DN00IsServiceInterfaceForMessageTypeValidation extends DN00IsDENAServiceInterface {
}
