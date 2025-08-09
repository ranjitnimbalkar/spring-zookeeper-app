package zookepper.as.distributed.coordinator.contoller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import zookepper.as.distributed.coordinator.service.DistributedBarrierService;
import zookepper.as.distributed.coordinator.service.DistributedCounterService;
import zookepper.as.distributed.coordinator.service.DistributedSemaphoreService;
import zookepper.as.distributed.coordinator.service.WorkerUsingBarrier;

@RestController
@RequestMapping("/zookeeper")
public class ZookeeperController {

    private final WorkerUsingBarrier workerUsingBarrier;
    private final DistributedSemaphoreService semaphoreService;
    private final DistributedCounterService counterService;
    private final DistributedBarrierService barrierService;

    public ZookeeperController(WorkerUsingBarrier barrierService, DistributedSemaphoreService semaphoreService, DistributedCounterService counterService, DistributedBarrierService barrierService1) {
        this.workerUsingBarrier = barrierService;
        this.semaphoreService = semaphoreService;
        this.counterService = counterService;
        this.barrierService = barrierService1;
    }


    @PostMapping("/barrier/set")
    public String setBarrier() throws Exception {
        barrierService.setBarrier();
        return "Barrier set!";
    }

    @PostMapping("/barrier/remove")
    public String removeBarrier() throws Exception {
        barrierService.removeBarrier();
        return "Barrier removed!";
    }


    @PostMapping("/barrier/work")
    public String barrierWork() throws Exception {
        workerUsingBarrier.doWork();
        return "Work Done!";
    }


    @GetMapping("/semaphore")
    public String acquireSemaphore() throws Exception {
        semaphoreService.acquireLease();
        return "Tried acquiring semaphore.";
    }

    @PostMapping("/counter/increment")
    public String incrementCounter() throws Exception {
        counterService.increment();
        return "Counter incremented to: " + counterService.getValue();
    }

    @GetMapping("/counter/value")
    public String getCounterValue() {
        return "Current counter value: " + counterService.getValue();
    }
}
