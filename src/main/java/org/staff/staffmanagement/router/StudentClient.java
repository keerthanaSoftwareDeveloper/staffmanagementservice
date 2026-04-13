package org.staff.staffmanagement.router;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Map;

@FeignClient("STUDENT-SERVICE")
public interface StudentClient {

    @PostMapping("/student/testStudent")
    Map<String, String> sendStaffMessage(Map<String,String> map);

}
