package zookepper.as.distributed.coordinator.job;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import zookepper.as.distributed.coordinator.service.LeaderElectionService;

@Component
@AllArgsConstructor
public class LeaderOnlyJob {

    private final LeaderElectionService leaderElectionService;

    @Scheduled(fixedRate = 5000) // Adjust the rate as needed
    public void execute() {
        if (leaderElectionService.isLeader()) {
            // Perform the job only if this instance is the leader
            System.out.println("Executing leader-only job.");
            // Add your job logic here
        } else {
            System.out.println("This instance is not the leader, skipping job execution.");
        }
    }


}
