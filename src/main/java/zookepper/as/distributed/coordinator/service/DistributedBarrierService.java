package zookepper.as.distributed.coordinator.service;

import lombok.RequiredArgsConstructor;
import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.recipes.barriers.DistributedBarrier;
import org.springframework.stereotype.Service;

@Service
public class DistributedBarrierService {

    private final CuratorFramework client;
    private final DistributedBarrier barrier;

    public DistributedBarrierService(CuratorFramework client) {
        this.client = client;
        this.barrier = new DistributedBarrier(client, "/distributed/barrier");
    }

    public void setBarrier() throws Exception {
        barrier.setBarrier();
    }

    public void removeBarrier() throws Exception {
        barrier.removeBarrier();
    }

    public void waitOnBarrier() throws Exception {
        System.out.println("Waiting on barrier...");
        barrier.waitOnBarrier();
        System.out.println("Barrier released!");
    }

}
