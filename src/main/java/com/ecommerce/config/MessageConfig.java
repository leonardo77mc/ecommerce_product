package com.ecommerce.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

/**
 * Configuración para el manejo de mensajes externalizados.
 * Permite cargar mensajes desde archivos .properties para internacionalización
 * y centralización de textos de la aplicación.
 */
@Configuration
public class MessageConfig {

    /**
     * Configura el MessageSource para cargar mensajes desde messages.properties
     * 
     * @return MessageSource configurado para UTF-8 y archivos de recursos
     */
    @Bean
    public MessageSource messageSource() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasename("messages");
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setUseCodeAsDefaultMessage(true); // Usa la clave como mensaje por defecto si no encuentra el mensaje
        return messageSource;
    }
}