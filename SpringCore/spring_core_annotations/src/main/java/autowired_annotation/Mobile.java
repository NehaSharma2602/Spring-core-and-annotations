package autowired_annotation;

import org.springframework.stereotype.Component;

@Component
public class Mobile {

	public Mobile() {
		System.out.println("Mobile class constructor");
	}
	public void Message() {
		System.out.println("Message of Mobile");
	}
}
