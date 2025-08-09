package zookepper.as.distributed.coordinator.service;

import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.recipes.leader.LeaderLatch;
import org.apache.curator.framework.recipes.leader.LeaderLatchListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@Slf4j
public class LeaderElectionService {

    private LeaderLatch leaderLatch;

    @Autowired
    public LeaderElectionService(CuratorFramework client,  @Value("${zookeeper.leaderPath}") String leaderPath) throws Exception {
        this.leaderLatch = new LeaderLatch(client, leaderPath, UUID.randomUUID().toString());
        this.leaderLatch.addListener(new LeaderLatchListener() {
            @Override
            public void isLeader() {
                System.out.println("This instance is now the leader.");
            }

            @Override
            public void notLeader() {
                System.out.println("This instance is not the leader anymore.");
            }
        });
        leaderLatch.start();
    }

    public boolean isLeader() {
        return leaderLatch.hasLeadership();
    }

    @PreDestroy
    public void close() throws IOException {
        leaderLatch.close();
    }

}
