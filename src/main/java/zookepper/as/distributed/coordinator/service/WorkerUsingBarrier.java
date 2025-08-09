package zookepper.as.distributed.coordinator.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WorkerUsingBarrier {

    private final DistributedBarrierService barrierService;

    public void doWork() {
        try {
            System.out.println("Worker is waiting on the barrier...");
            barrierService.waitOnBarrier();
            barrierService.setBarrier();
            System.out.println("Worker has passed the barrier and is doing work...");
            // Simulate work
            Thread.sleep(10000);
            System.out.println("Worker has completed work.");
            barrierService.removeBarrier();
        } catch (Exception e) {
            System.err.println("Error while waiting on barrier: " + e.getMessage());
        }
    }

}
