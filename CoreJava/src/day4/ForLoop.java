package day4;

public class ForLoop {

	
	public static void main(String[] args) {
		
		
		for(int i = 1; i<= 40 ;i++) 
		{
			System.out.println("Give sweets "+ i);
			if(i == 20)
			{
				break;
			}
		}
		
		// Reverse the given String - String name = Bala ; O/p alaB
		
		for(int i = 40; i > 0 ;i--) 
		{
			
			if(i == 20)
			{
				continue;
			}	
			System.out.println("Give sweets "+ i);
		}
	}
}
