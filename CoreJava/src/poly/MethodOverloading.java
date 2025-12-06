package poly;

public class MethodOverloading {

	//polymorphism - Poly many , morphim different form
	
	// Types of polymorphism
	//1. Method overloading or compile time polymorphism
	//2. Method overriding or run time polymorphism
	
	//A class will have Same method with different parameter or dataType
	
	public void add() 
	{
		int i = 10;
		int j = 20;
		int sum = i+j;
		System.out.println(sum);
	}
	
	public void add(int i, int j) 
	{
		int sum = i+j;
		System.out.println(sum);
	}
	
	public void add(int i, int j, int k) 
	{
		int sum = i+j+k;
		System.out.println(sum);
	}
	
	
	public void add(String i, String j) 
	{
		String sum = i+j;
		System.out.println(sum);
	}
	
	
	public static void main(String[] args) {
		
		MethodOverloading obj = new MethodOverloading();
		obj.add();
		obj.add(200, 400);
		obj.add(20, 40, 90);
		obj.add("Bala", "murugan");
	}
}
