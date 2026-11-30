package com.zouhari.orderservice.events;

import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.DisallowReplay;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Component
@ProcessingGroup("order-integration")
@DisallowReplay
@RequiredArgsConstructor
public class OrderIntegrationPublisher {
    private final StreamBridge streamBridge;
    @EventHandler
    public void on(OrderActivatedEvent event) {
        boolean sent = streamBridge.send("orders-out-0", MessageBuilder.withPayload(event).setHeader("orderId", event.id()).build());
        if (!sent) throw new IllegalStateException("Kafka publication failed");
    }
}
