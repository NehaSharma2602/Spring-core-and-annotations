package loose_coupling_without_autowired;

// suppose it is predefined class
public class ElectricEngine implements Engine {

	@Override
	public void HasEngine() {
		System.out.println("Electric Engine");
		
	}

}
