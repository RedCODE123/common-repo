package com.common.scaffold.starter.log;

import com.common.scaffold.common.response.BaseResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/audit")
public class AuditLogTestController {

    @GetMapping("/ping")
    public BaseResponse ping() {
        return BaseResponse.success();
    }
}
