package jee_container;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Jee_Container_Demo {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
		
		// Dependency Injection
		FirstPojoClass fpc = (FirstPojoClass)context.getBean(FirstPojoClass.class);
		fpc.message();
	
		SecondPojoClass spc = (SecondPojoClass)context.getBean("secondPojoClass");
		spc.message();
	
	}
}
