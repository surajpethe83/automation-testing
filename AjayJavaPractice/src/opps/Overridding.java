package opps;

public class Overridding {

	public static void main(String[] args) {
		ChildclassB c = new ChildclassB();
		c.display();
		ParentClassA p = new ChildclassB();
		p.display(); // parent method
//		ChildclassB c = new ParentClassA(); // not possible
		c.display();
		
	}
}
