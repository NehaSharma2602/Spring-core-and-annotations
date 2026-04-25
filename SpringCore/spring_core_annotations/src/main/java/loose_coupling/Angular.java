package loose_coupling;

import org.springframework.stereotype.Component;

@Component("angular")
public class Angular implements FrontEnd {

	@Override
	public void createFrontEnd() {
		System.out.println("backend is created using angular");
		
	}

}
