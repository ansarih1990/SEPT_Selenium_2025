package day3;

import java.time.LocalDate;

public class ReturnTypeExamples {

	
	
	// Return  type = Void - it wont return anything - checking bank balance in ATM machine
	public void add(int i, int j ) 
	{
		int output = i+j;
		System.out.println(output);	
	}

	public int add1(int i, int j ) 
	{
		int output = i+j;
		System.out.println(output);	
		
		return output;
	}
	
	
	public static void main(String[] args) {
		
		ReturnTypeExamples obj = new ReturnTypeExamples();
		int age = obj.add1(20, 40);
		
		System.out.println("My age is "+ age);
		
		LocalDate currentDate = LocalDate.now(); 
		System.out.println(currentDate.getYear());
		
	}
	
	// Calculate age --getAge(DOB year)
}
