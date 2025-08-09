package zookepper.as.distributed.coordinator.service;

import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.recipes.locks.InterProcessSemaphoreV2;
import org.apache.curator.framework.recipes.locks.Lease;
import org.apache.curator.utils.CloseableUtils;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class DistributedSemaphoreService {

    private final CuratorFramework client;
    private final InterProcessSemaphoreV2 semaphore;

    public DistributedSemaphoreService(CuratorFramework client) {
        this.client = client;
        this.semaphore = new InterProcessSemaphoreV2(client, "/distributed/semaphore", 2); // 2 is the number of permits
    }

    public void acquireLease() throws Exception {
        Lease lease = semaphore.acquire(5, TimeUnit.SECONDS);
        if (lease != null) {
            System.out.println("Lease acquired! Doing work...");
            Thread.sleep(10000);
            CloseableUtils.closeQuietly(lease);
            System.out.println("Lease released.");
        } else {
            System.out.println("Could not acquire lease.");
        }
    }




}
