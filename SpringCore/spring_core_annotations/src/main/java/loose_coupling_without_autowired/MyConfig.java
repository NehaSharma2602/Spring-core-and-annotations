package loose_coupling_without_autowired;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;


@Configuration
@ComponentScan(basePackages = "loose_coupling_without_autowired")
public class MyConfig {

	@Bean("electric")
	@Primary
	public ElectricEngine getElectricEngine() {
		return new ElectricEngine();
	}
	
	@Bean("petrol")
	public PetrolEngine getPetrolEngine() {
		return new PetrolEngine();
	}
}
