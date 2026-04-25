package jee_container;

import org.springframework.stereotype.Component;

@Component
public class FirstPojoClass {

	public FirstPojoClass() {
		System.out.println("First Pojo Class Constructore has been called");
	}
	
	public void message() {
		System.out.println("First Pojo Class message");
	}
}
