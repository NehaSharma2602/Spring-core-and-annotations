package jee_container;



import org.springframework.stereotype.Component;

@Component("secondPojoClass")
public class SecondPojoClass {

	public SecondPojoClass() {
		System.out.println("Second Pojo Class Constructore has been called");
	}
	
	public void message() {
		System.out.println("Second Pojo Class message");
	}
}
