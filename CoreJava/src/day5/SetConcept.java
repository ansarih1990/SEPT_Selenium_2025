package day5;

import java.util.HashSet;
import java.util.Set;

public class SetConcept {

	
String name = "Bala";
	
	//Collection -->SET
	
	// SET - UnOrdered Collection - It will not maintain insertion  order 
// It wont allow duplicate
	
	public static void main(String[] args) {
		
		Set<String> studentNames = new HashSet<String>();
		
		studentNames.add("Bala"); //0
		studentNames.add("John"); //1
		studentNames.add("Shivya"); //2
		studentNames.add("Mahe"); //3
		studentNames.add("John"); //4
		studentNames.add(null); //5
		studentNames.add(null); //6
		
		System.out.println(studentNames);
		
		System.out.println(studentNames.size());
		System.out.println(studentNames.contains("Murugan"));
		
		System.out.println(studentNames.isEmpty());
		System.out.println(studentNames.remove("John"));
		
		System.out.println(studentNames);
		//studentNames.clear();
		System.out.println(studentNames);
		System.out.println(studentNames.isEmpty());
		
		for (String name : studentNames)
		{
			System.out.println("Name --> "+name);
		}
		
	}
	
}
