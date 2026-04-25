package value_annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Value_Annotation_Demo {

	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(MyValueConfig.class);
		
		Student s = context.getBean(Student.class);
		
		System.out.println(s);
	}
}
