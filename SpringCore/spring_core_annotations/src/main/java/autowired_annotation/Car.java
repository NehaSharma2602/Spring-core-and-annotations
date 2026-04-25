package autowired_annotation;

import org.springframework.stereotype.Component;

@Component
public class Car {

	public Car() {
		System.out.println("Car class constructor");
	}
	public void Message() {
		System.out.println("Message of Car");
	}
}
