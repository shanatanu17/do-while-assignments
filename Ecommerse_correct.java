import java.util.*;


public class Ecommerse_correct
{
	public static void main(String s[])
	{
		Scanner sc = new Scanner(System.in);
		int totalbill = 0;
		int flag=0;
		
		do
		{
			System.out.println("1. clothes  - 5000");
			System.out.println("2. bike  - 10000");
			System.out.println("3. laptop - 6000");
			System.out.println("4. phone  - 8000");
			
			System.out.println(" Enter choice ");
			String ch = sc.next();
			
			
			switch(ch)
			{
				case "1":totalbill = totalbill+5000;
				break;
				
				case "2":totalbill=totalbill+10000;
				break;
				
				case "3":totalbill=totalbill+6000;
				break;
				
				case "4":totalbill=totalbill+8000;
				break;
				
				case "checkout":
				System.out.println(" Total bill is made rs " + totalbill);
				flag=1;
				break;
				
				
				case "skip":
				continue;
			}
			
			
			if(flag == 1)
			{ 
			    break;
			}
			
			
			
			
			
		}while(true);
	}
}