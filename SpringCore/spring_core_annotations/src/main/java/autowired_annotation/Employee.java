package autowired_annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("emp")
public class Employee {

	@Autowired
	public House house;
	
	public Car car;
	
	public Employee(@Autowired Car car) {
		super();
		this.car = car;
	}

	private Mobile mobile;


	public Mobile getMobile() {
		return mobile;
	}

	@Autowired
	public void setMobile(Mobile mobile) {
		this.mobile = mobile;
	}

	@Override
	public String toString() {
		return "Employee [house=" + house + ", car=" + car + ", mobile=" + mobile + "]";
	}
	
	
}
