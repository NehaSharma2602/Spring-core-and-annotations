package scope_annotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton") //=> every time spring container will return same object
//@Scope("prototype") //=> every time spring container will create and return new obj
public class Cricketer {

	public Cricketer() {
		System.out.println("constructor of cricketer class is called");
	}
	
	@Value("Virat Kohli")
	private String name;
	
	@Value("50")
	private Integer runs;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getRuns() {
		return runs;
	}

	public void setRuns(Integer runs) {
		this.runs = runs;
	}

	@Override
	public String toString() {
		return "Cricketer [name=" + name + ", runs=" + runs + "]";
	}
	
	
}
