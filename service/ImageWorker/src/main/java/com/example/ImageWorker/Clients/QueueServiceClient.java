package com.example.ImageWorker.Clients;

import com.example.shared.Task;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "queue-service")
public interface QueueServiceClient {

    @GetMapping("/queue/dequeue")
    Task getFrontTask();

    @PostMapping("/queue/dequeue")
    Task popFrontTask(@RequestParam("id") String taskId);

    @PostMapping("/queue/markTaskAsCompleted")
    void markTaskAsCompleted(@RequestBody Task task);
}
