package com.zouhari.analyticsservice.config;

import com.zouhari.analyticsservice.events.OrderActivatedEvent;
import com.zouhari.analyticsservice.model.*;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.*;
import org.apache.kafka.streams.state.WindowStore;
import org.apache.kafka.common.utils.Bytes;
import org.springframework.kafka.support.serializer.JsonSerde;
import org.springframework.context.annotation.*;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.function.Consumer;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Configuration
public class OrderAnalyticsTopology {
    public static final String STORE = "order-windows";
    @Bean
    public OrderTimestampExtractor orderTimestampExtractor() { return new OrderTimestampExtractor(); }
    @Bean
    public Consumer<KStream<String,OrderActivatedEvent>> aggregate() {
        return input -> {
            var eventSerde = new JsonSerde<>(OrderActivatedEvent.class).noTypeInfo();
            var statsSerde = new JsonSerde<>(OrderStats.class).noTypeInfo();
            var windowSerde = new JsonSerde<>(WindowStats.class).noTypeInfo();
            input.filter((key,e) -> key != null && e != null && key.equals(e.id()) && e.totalAmount() != null && e.totalAmount().signum() >= 0)
                .processValues(new OrderDeduplicator())
                .groupBy((key,e) -> "all-orders", Grouped.with(Serdes.String(), eventSerde))
                .windowedBy(TimeWindows.ofSizeAndGrace(Duration.ofSeconds(5), Duration.ofHours(1)))
                .aggregate(() -> new OrderStats(0, new BigDecimal("0.00")),
                    (key,event,stats) -> stats.add(event.totalAmount()),
                    Materialized.<String,OrderStats,WindowStore<Bytes,byte[]>>as(STORE)
                        .withKeySerde(Serdes.String()).withValueSerde(statsSerde).withRetention(Duration.ofHours(24)).withCachingDisabled())
                .toStream()
                .map((window,stats) -> KeyValue.pair(Long.toString(window.window().start()),
                    new WindowStats(window.window().start(),window.window().end(),stats.count(),stats.totalAmount())))
                .to("order-statistics", Produced.with(Serdes.String(),windowSerde));
        };
    }
}
