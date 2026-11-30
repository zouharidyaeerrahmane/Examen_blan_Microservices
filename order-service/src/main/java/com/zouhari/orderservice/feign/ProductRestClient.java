package com.zouhari.orderservice.feign;

import com.zouhari.orderservice.model.ProductRef;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@FeignClient(name="inventory-service")
public interface ProductRestClient {
    @GetMapping("/query/products/{id}")
    ProductRef get(@PathVariable("id") String id);
}
