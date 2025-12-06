package assignment;

public class MarkCalculator {

	public void result () {
		int mark = 85;
		if (mark==0 || mark <40)
		{ System.out.println("Failed "+ mark);
		}
		else if (mark >=40 && mark <60)
		{ System.out.println("Pass 3rd Class " + mark);
		}
		else if (mark >=60 && mark <80)
		{System.out.println("Pass 2nd Class " + mark);
		}
		else if (mark >=80 && mark <100)
		{System.out.println("Pass 1st Class "+ mark);
		}
		else
		{ System.out.println(mark +" Is Invalid value, Please enter valid input ");
		}
	}
	
	 public static void main(String[] args) {
		 MarkCalculator obj = new MarkCalculator ();
		 obj.result();
		 System.out.println("End of program");
		
	}
}
