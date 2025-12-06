package day4;

public class Conditions {




	public static void main(String[] args) {

		String name = "JohnMark";

		//Simple if else

		//if(name.equals("bala"))
		//if(name.equalsIgnoreCase("Bala"))
		if(name.contains("Bala") || name.contains("John"))
		{
			System.out.println("Data Matched");
		}

		else if(name.equals("John"))
		{
			System.out.println("Data matched with John");
		}

		else if(name.equals("Shiva"))
		{
			System.out.println("Data matched with Shiva");
		}

		else if(name.equals("Vjiay"))
		{
			System.out.println("Data matched with Vjiay");
		}

		else 
		{
			System.out.println("Data Not Matched");
		}


// Number comparison
		int mark = 41;
		if(mark == 30)
		{
			System.out.println("mark is 30");
		}
		
		// && - AND condition
		// || - OR condition
		
		else if (mark >=31 && mark <40)
		{
			System.out.println("Studnet mark is inbetween 31 and 39");
			
		}		
		else 
		{
			System.out.println("Invalid data");
		}
	}

}
