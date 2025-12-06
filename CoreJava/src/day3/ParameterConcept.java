package day3;

public class ParameterConcept {

	
	
	public void add() 
	{
		int i = 10;
		int j = 20;
		int sum = i+j;
		System.out.println("Sum is "+ sum);
	}
	
	public void add1(int i, int j) 
	{
		
		int sum = i+j;
		System.out.println("Sum is "+ sum);
	}
	
	public void getFullName(String fname, String lname) 
	{
		String fullname = fname + lname;
		System.out.println("My full name is "+ fullname);
		
	}
	
	public static void main(String[] args) {
		
		ParameterConcept obj = new ParameterConcept();
		obj.add();
		obj.add();
		
		obj.add1(2, 3);
		obj.add1(20, 40);
		obj.add1(300, 600);
		
		obj.getFullName("Bala", "Murugan");
		obj.getFullName("B", "Spark");
		
	}
	
	
}
