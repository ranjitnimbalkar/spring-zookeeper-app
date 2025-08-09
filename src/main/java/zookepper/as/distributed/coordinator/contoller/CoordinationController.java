package zookepper.as.distributed.coordinator.contoller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import zookepper.as.distributed.coordinator.service.DistributedLockService;
import zookepper.as.distributed.coordinator.service.LeaderElectionService;

@RestController
public class CoordinationController {

    private final DistributedLockService lockService;
    private final LeaderElectionService leaderService;

    public CoordinationController(DistributedLockService lockService, LeaderElectionService leaderService) {
        this.lockService = lockService;
        this.leaderService = leaderService;
    }

    @GetMapping("/lock-action")
    public String lockAction() throws InterruptedException {
        lockService.executeWithLock("/locks/my-task", () -> {
                    System.out.println("Executing critical section logic");
                    try {
                        Thread.sleep(10000); // Simulate some processing time
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        );
        Thread.sleep(5000); // Simulate some processing time
        return "Attempted to run critical section";
    }

    @GetMapping("/leader-status")
    public String checkLeader() {
        return leaderService.isLeader() ? "I am the leader" : "I am not the leader";
    }
}
