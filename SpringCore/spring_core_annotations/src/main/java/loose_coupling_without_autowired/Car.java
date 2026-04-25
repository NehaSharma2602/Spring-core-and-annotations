package loose_coupling_without_autowired;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("car")
public class Car {

	@Autowired
	@Qualifier("petrol")
	public Engine eg;
}
