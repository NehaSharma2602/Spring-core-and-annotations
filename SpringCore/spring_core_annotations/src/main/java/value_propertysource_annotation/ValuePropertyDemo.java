package value_propertysource_annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ValuePropertyDemo {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(MyPropertyConfig.class);
		
		User u = context.getBean(User.class);
		System.out.println(u);
	}
}
