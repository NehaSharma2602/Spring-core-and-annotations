package loose_coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class LooseCouplingDemo {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
		
		BackEnd be = (BackEnd)context.getBean("backend");
		
		be.fe.createFrontEnd();
	}
}
