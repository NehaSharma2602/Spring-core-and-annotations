package autowired_annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AutowiredDemo {

	
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(MyAutowiredConfig.class);
		
		Employee emp1 = (Employee)context.getBean("emp");
		
		emp1.getMobile().Message();
		emp1.car.Message();
		emp1.house.Message();
	}
}
