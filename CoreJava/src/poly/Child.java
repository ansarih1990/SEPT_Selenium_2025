package poly;

public class Child extends Parent{

	
// Overriding -Child class will have same method signature as of parent class is called method overrding
	
	public void propertyDetails() 
	{
		System.out.println("Child have flat");
	}
	
	public void childAge() 
	{
		System.out.println("Child age is 20");
	}
	
	public static void main(String[] args) {
		
//		Child obj = new Child();
//		obj.parentAge();
//		obj.childAge();
//		obj.propertyDetails();
		
		Parent obj1 = new Child();
		obj1.propertyDetails();
		
		
	}
}
