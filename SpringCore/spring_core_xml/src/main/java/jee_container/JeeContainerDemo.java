package jee_container;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class JeeContainerDemo {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("jee_container.xml");
		
		SecondPojoClass spc = (SecondPojoClass)context.getBean("secondPojoClass");
		spc.message();
	}
}
