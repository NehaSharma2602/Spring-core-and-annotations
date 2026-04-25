package lazy_annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import scope_annotation.ScopeConfig;

public class LazyAnnotationDemo {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(DummyConfig.class);
		
		Dummy d = context.getBean(Dummy.class);
	}
}
