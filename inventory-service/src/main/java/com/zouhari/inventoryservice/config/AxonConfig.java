package com.zouhari.inventoryservice.config;

import org.axonframework.config.ConfigurerModule;
import org.axonframework.eventhandling.PropagatingErrorHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Configuration
public class AxonConfig {
    @Bean
    public ConfigurerModule eventErrors() {
        return configurer -> configurer.eventProcessing(ep ->
            ep.registerDefaultListenerInvocationErrorHandler(c -> PropagatingErrorHandler.instance()));
    }
}
