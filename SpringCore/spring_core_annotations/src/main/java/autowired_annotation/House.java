package autowired_annotation;

import org.springframework.stereotype.Component;

@Component
public class House {

	public House() {
		System.out.println("House class constructor");
	}
	public void Message() {
		System.out.println("Message of House");
	}
}
