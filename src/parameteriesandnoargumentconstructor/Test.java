package parameteriesandnoargumentconstructor;

public class Test {

	
	 public static void main(String[] args) {
		
		 
		  Sample Suhas = new Sample( 23,"Suhas");
		  
		   Sample Kiran = new Sample();
		   
		   System.out.println(Kiran.rollnumber);
		   
		   System.out.println(Kiran.name);
		   
		   System.out.println(Suhas.rollnumber);
		   System.out.println(Suhas.name);
	}
}
