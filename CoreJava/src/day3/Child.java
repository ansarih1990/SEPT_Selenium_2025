package day3;

public class Child extends Parent{


	int childAge = 7;
	
	public void childProp() 
	{
		System.out.println("Child owns toy car");
	}
	
	public static void main(String[] args) {
		
		Child obj = new Child();
		
		System.out.println(obj.childAge);
		obj.childProp();
		
		System.out.println(obj.parentAge);
		obj.parentProp();
		
		System.out.println(obj.grandParentAge);
		obj.grandParentProp();
	}
}
