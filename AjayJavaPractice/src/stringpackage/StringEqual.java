package stringpackage;

public class StringEqual {

	
		
		public static void main(String[] args) {
			String s1="Ajay Automates";
			String s2="Ajay Automates";
			String s3=new String("Ajay Automates");
			String s4=new String("Ajay Automates");
			System.out.println(s1==s3);//compares the reference/memory
			System.out.println(s1.equals(s3));//compares values
			System.out.println(s3==s4);//compares the reference/memory
			System.out.println(s3.equals(s4));
			
		}
		
	
}
