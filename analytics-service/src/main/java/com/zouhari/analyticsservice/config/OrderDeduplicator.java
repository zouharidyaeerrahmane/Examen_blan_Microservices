package com.zouhari.analyticsservice.config;

import com.zouhari.analyticsservice.events.OrderActivatedEvent;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.processor.api.*;
import org.apache.kafka.streams.state.*;
import java.util.Set;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class OrderDeduplicator implements FixedKeyProcessorSupplier<String, OrderActivatedEvent, OrderActivatedEvent> {
    @Override public Set<StoreBuilder<?>> stores() {
        return Set.of(Stores.keyValueStoreBuilder(Stores.persistentKeyValueStore("seen-orders"), Serdes.String(), Serdes.Long()));
    }
    @Override public FixedKeyProcessor<String, OrderActivatedEvent, OrderActivatedEvent> get() { return new DedupProcessor(); }
    /**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
    private static class DedupProcessor extends ContextualFixedKeyProcessor<String, OrderActivatedEvent, OrderActivatedEvent> {
        @Override public void process(FixedKeyRecord<String,OrderActivatedEvent> record) {
            KeyValueStore<String,Long> store = context().getStateStore("seen-orders");
            if (store.get(record.key()) == null) {
                store.put(record.key(), record.value().activatedAt());
                context().forward(record);
            }
        }
    }
}
