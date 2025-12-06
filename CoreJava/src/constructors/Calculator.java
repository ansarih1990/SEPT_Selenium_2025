package constructors;

public class Calculator {

	
	// 1. Constructor name will always same as classname
	//2. Its a special type of method
	// 3. Do not have return type
	//4. It will be called during object creation 
	//5. It is used to initialize  any value or to run any pre conditions
	//6. Overloading is possible 
	
	int i = 0;
	int j = 0;
	
	public Calculator() 
	{
		System.out.println("Iam constructor");
		i = 200;
		j = 400;
	}
	
	public Calculator(int no1, int no2) 
	{
		System.out.println("Iam parameter constructor");
		i = no1;
		j = no2;
	}
	
	public void add() 
	{
		int sum = i+j;
		System.out.println(sum);
	}
	
	public static void main(String[] args) {
		
		//classname obj = new constructor
		Calculator obj = new Calculator(2,4);
		obj.add();
	}
}
