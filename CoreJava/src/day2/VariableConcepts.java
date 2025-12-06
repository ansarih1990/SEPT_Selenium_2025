package day2;

public class VariableConcepts {
	
	//Datatype variableName = "Value";
	
	//1. Class variable or instance variable
	//2. static variable
	//3. local variable
	
	String name = "John";  //class variable
	static int age = 36;   // static variable

	public static void main(String[] args) {
		
		String location = "chennai"; // local variable
		
		//classname objname = new classname();
		VariableConcepts obj = new VariableConcepts();
		
		System.out.println("My name is " + obj.name);
		System.out.println("My age is "+ age);
		
		System.out.println("my location is "+location);
		
	}
	
}
