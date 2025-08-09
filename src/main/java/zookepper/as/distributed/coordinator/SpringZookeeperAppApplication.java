package zookepper.as.distributed.coordinator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SpringZookeeperAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringZookeeperAppApplication.class, args);
	}

}
