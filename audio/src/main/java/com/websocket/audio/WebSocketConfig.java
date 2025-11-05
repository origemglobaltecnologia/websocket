package com.websocket.audio; // <-- PACOTE ATUALIZADO

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

/**
 * Configuração do Spring para habilitar e registrar o WebSocket Handler.
 */
@Configuration
@EnableWebSocket // Habilita o suporte a WebSockets no Spring Boot
public class WebSocketConfig implements WebSocketConfigurer {

    private final AudioSocketHandler audioSocketHandler;

    // Injeta o handler criado
    public WebSocketConfig(AudioSocketHandler audioSocketHandler) {
        this.audioSocketHandler = audioSocketHandler;
    }

    /**
     * Registra o handler de áudio no endpoint "/audio".
     */
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        // O endpoint permanece /audio, mas agora sob o contexto da nova aplicação
        registry.addHandler(audioSocketHandler, "/audio") 
                .setAllowedOrigins("*"); 
    }
}

