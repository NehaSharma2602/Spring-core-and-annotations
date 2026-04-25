package scope_annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ScopeDemo {

	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(ScopeConfig.class);
		
	    Cricketer c1= context.getBean(Cricketer.class);
	    
	    System.out.println(c1);
	    c1.setRuns(80);
	    
	    Cricketer c2= context.getBean(Cricketer.class);
	    
	    System.out.println(c2);
	   
	}
	
}
