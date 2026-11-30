package com.zouhari.analyticsservice.controllers;

import com.zouhari.analyticsservice.config.OrderAnalyticsTopology;
import com.zouhari.analyticsservice.model.*;
import org.apache.kafka.streams.state.*;
import org.apache.kafka.streams.errors.InvalidStateStoreException;
import org.springframework.cloud.stream.binder.kafka.streams.InteractiveQueryService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import lombok.RequiredArgsConstructor;
import java.time.Instant;
import java.util.*;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@RestController
@RequestMapping("/stats")
@RequiredArgsConstructor
public class AnalyticsController {
    private final InteractiveQueryService queries;
    @GetMapping
    public List<WindowStats> stats(@RequestParam(defaultValue="300") long seconds) {
        if (seconds < 5 || seconds > 86400) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"seconds must be 5..86400");
        Instant now = Instant.now();
        var result = new ArrayList<WindowStats>();
        try {
            ReadOnlyWindowStore<String,OrderStats> store = queries.getQueryableStore(OrderAnalyticsTopology.STORE, QueryableStoreTypes.windowStore());
            try (var it = store.fetch("all-orders", now.minusSeconds(seconds), now)) {
                while (it.hasNext()) {
                    var entry = it.next();
                    result.add(new WindowStats(entry.key,entry.key + 5000,entry.value.count(),entry.value.totalAmount()));
                }
            }
        } catch (InvalidStateStoreException | IllegalStateException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Analytics store is starting");
        }
        return result;
    }
}
