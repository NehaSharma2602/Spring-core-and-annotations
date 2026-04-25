package lazy_annotation;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy // now the spring container will not create the object directly but it will create when we ask him to create
public class Dummy {

	public Dummy() {
		System.out.println("dummy constructor called");
	}
}
