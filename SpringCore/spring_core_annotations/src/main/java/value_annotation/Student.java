package value_annotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

	@Value("101")
	private Integer id;
	
	private String name;
	
	private Double percentage;

	public Double getPercentage() {
		return percentage;
	}

	@Value("80.0")
	public void setPercentage(Double percentage) {
		this.percentage = percentage;
	}

	public Student(@Value("Neha") String name) {
		super();
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", percentage=" + percentage + "]";
	}
	
	
	
	
}
