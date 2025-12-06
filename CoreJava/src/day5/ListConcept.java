package day5;

import java.util.ArrayList;
import java.util.List;

public class ListConcept {

	
	
	String name = "Bala";
	
	//Collection --> LIST | SET | MAP
	
	// LIST - Ordered Collection - It will maintain insertion  order 
	
	public static void main(String[] args) {
		
		List<String> studentNames = new ArrayList<String>();
		
		studentNames.add("Bala"); //0
		studentNames.add("John"); //1
		studentNames.add("Shivya"); //2
		studentNames.add("Mahe"); //3
		studentNames.add("John"); //4
		studentNames.add(null); //5
		studentNames.add(null); //6
		
		System.out.println(studentNames);
		System.out.println(studentNames.get(2));
		System.out.println(studentNames.getFirst());
		System.out.println(studentNames.getLast());
		System.out.println(studentNames.size());
		System.out.println(studentNames.contains("Murugan"));
		System.out.println(studentNames.indexOf("Mahe"));
		System.out.println(studentNames.isEmpty());
		System.out.println(studentNames.remove(6));
		
		System.out.println(studentNames);
		System.out.println(studentNames.removeFirst());
		System.err.println(studentNames.removeLast());
		System.out.println(studentNames);
		//studentNames.clear();
		System.out.println(studentNames);
		System.out.println(studentNames.isEmpty());
		
		//normal for loop
		for(int i = 0; i < studentNames.size(); i++) 
		{
			
			System.out.println("Welcome " + studentNames.get(i));
		}
		
		// enhance for loop
		
		for (String name : studentNames)
		{
			System.out.println(name);
		}
	}
	
}
