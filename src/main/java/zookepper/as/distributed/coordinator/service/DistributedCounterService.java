package zookepper.as.distributed.coordinator.service;

import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.recipes.shared.SharedCount;
import org.apache.curator.framework.recipes.shared.SharedCountListener;
import org.apache.curator.framework.recipes.shared.SharedCountReader;
import org.apache.curator.framework.recipes.shared.VersionedValue;
import org.apache.curator.framework.state.ConnectionState;
import org.springframework.stereotype.Service;

@Service
public class DistributedCounterService {
    private final SharedCount counter;

    public DistributedCounterService(CuratorFramework client) throws Exception {
        this.counter = new SharedCount(client, "/demo/counter", 0);
        counter.addListener(new SharedCountListener() {
            @Override
            public void stateChanged(CuratorFramework client, ConnectionState newState) {

            }

            @Override
            public void countHasChanged(SharedCountReader sharedCountReader, int newCount) {
                System.out.println("Counter changed to: " + newCount);
            }

        });
        counter.start();
    }

    public void increment() throws Exception {
        VersionedValue<Integer> current = counter.getVersionedValue();
        counter.trySetCount(current, current.getValue() + 1);
    }

    public int getValue() {
        return counter.getCount();
    }
}
