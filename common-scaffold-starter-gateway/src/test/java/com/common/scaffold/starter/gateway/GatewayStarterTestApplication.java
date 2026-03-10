package com.common.scaffold.starter.gateway;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootConfiguration
@EnableAutoConfiguration
public class GatewayStarterTestApplication {

    @RestController
    public static class GatewayTestController {

        @GetMapping("/gateway/ping")
        public ResponseEntity<String> ping() {
            return ResponseEntity.ok("pong");
        }
    }
}
