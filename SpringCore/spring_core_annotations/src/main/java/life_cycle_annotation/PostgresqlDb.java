package life_cycle_annotation;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.stereotype.Component;

@Component
public class PostgresqlDb {

	
	
	@PostConstruct
	public void createConnection() {
		System.out.println("Connection is created");
	}
	public PostgresqlDb() {
		System.out.println("Contructor invoked");
	}
	
	@PreDestroy
	public void destroyConnection() {
		System.out.println("connection is closed");
	}
}
