package com.zouhari.analyticsservice.config;

import com.zouhari.analyticsservice.events.OrderActivatedEvent;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.streams.processor.TimestampExtractor;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class OrderTimestampExtractor implements TimestampExtractor {
    @Override public long extract(ConsumerRecord<Object,Object> record, long partitionTime) {
        return record.value() instanceof OrderActivatedEvent e ? e.activatedAt() : record.timestamp();
    }
}
