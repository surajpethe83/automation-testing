package interfaceabstraction;

public class ChildInterface implements Interface1 {

	@Override
	public void display() {
		System.out.println("Interface method");

	}

	public void diplay() {
		System.out.println("Class method");
	}
	
}
