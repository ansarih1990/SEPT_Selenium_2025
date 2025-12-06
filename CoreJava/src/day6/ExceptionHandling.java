package day6;

import java.util.ArrayList;
import java.util.List;

public class ExceptionHandling {

	
	// 1. CompileTime Exception or checked exception
	// 2. Runtime exception or unchecked exception ---> try catch and finally block
	
	int name = 200;
	
	public static void main(String[] args) {
		
		try {
		
		List<String> students = new ArrayList<String>();
		students.add("Bala"); //0
		students.add("John"); //1
		students.add("Ravi"); //2
		
		System.out.println(students.get(2));
		}
				
		catch(NullPointerException e)
		{
			System.out.println("Null pointer exception please check obj creation");
			System.out.println(e.getLocalizedMessage());
		}
		catch(IndexOutOfBoundsException e)
		{
			System.out.println("Please enter index less than 3");
			System.out.println(e.getLocalizedMessage());
		}
		
		catch(Exception e)
		{
			System.out.println("Iam super parent of all type of exception in java");
			System.out.println(e.getLocalizedMessage());
		}
		
		finally 
		{
			System.out.println("Finally --> I will run always...");
		}
	}
	
}
