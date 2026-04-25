package loose_coupling_without_autowired;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class LooseCouplingWithoutAutoWiredDemo {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
		
		Car car = (Car)context.getBean("car");
		car.eg.HasEngine();
	}
}
