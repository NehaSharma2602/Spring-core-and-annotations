package loose_coupling;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("react")
@Primary
public class React implements FrontEnd {

	@Override
	public void createFrontEnd() {
		System.out.println("Frontend is created using react");
		
	}

}
