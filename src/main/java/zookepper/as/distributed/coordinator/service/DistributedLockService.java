package zookepper.as.distributed.coordinator.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.recipes.locks.InterProcessMutex;
import org.springframework.stereotype.Component;

import static java.util.concurrent.TimeUnit.SECONDS;

@Component
@Slf4j
@RequiredArgsConstructor
public class DistributedLockService {

    private final CuratorFramework curatorFramework;

    // Implement methods for acquiring and releasing distributed locks using CuratorFramework,
    // For example, you can use InterProcessMutex or InterProcessSemaphore to manage locks.

    // Example method to acquire a lock
    public void executeWithLock(String lockPath, Runnable task) {
        try {
            // Create an InterProcessMutex or similar lock
            InterProcessMutex lock = new InterProcessMutex(curatorFramework, lockPath);
            try {
                // Attempt to acquire the lock
                if (lock.acquire(5, SECONDS)) {
                    log.info("Lock acquired at path: {}", lockPath);
                    // Lock acquired, execute the task
                    task.run();
                } else {
                    // Handle the case where the lock could not be acquired
                    System.out.println("Could not acquire lock at path: " + lockPath);
                }
            } finally {
                // Ensure the lock is released
                if (lock.isAcquiredInThisProcess()) {
                    lock.release();
                }
            }
        } catch (Exception e) {
            // Handle exceptions, such as lock acquisition failure
           log.error("Error while executing task with lock at path: {}", lockPath, e);
            throw new RuntimeException("Failed to execute task with distributed lock", e);
        }
    }
}
