package com.zouhari.orderservice.feign;

import com.zouhari.orderservice.model.CustomerRef;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@FeignClient(name="customer-service")
public interface CustomerRestClient {
    @GetMapping("/query/customers/{id}")
    CustomerRef get(@PathVariable("id") String id);
}
