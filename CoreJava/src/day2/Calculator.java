package day2;

public class Calculator {

	int i = 100; // hard coded data
	int j = 200;
	
	static int a = 10;
	static int b = 20;


	// Non static method
	public void add() 
	{
		//int sum = a+b;
		int sum = i+j;
		System.out.println("Sum of 2 number is "+ sum);
	}
	
	//static method
	public static void sub() 
	{
		int diff = b-a;
		System.out.println("Diff of 2 number is "+ diff);

	}

	public static void main(String[] args)
	{
		System.out.println("Iam main method");
		
		Calculator cal = new Calculator();
		cal.add();
		cal.add();
		cal.add();
		cal.add();
		cal.add();
		cal.add();
		sub();

	}


}
