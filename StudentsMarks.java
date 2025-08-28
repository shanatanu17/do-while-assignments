import java.util.*;

public class StudentsMarks
{
	public static void main(String s[])
	{
		Scanner sc = new Scanner(System.in);
		
		int totalmarks = 0;
		int count=0;
		
		
		do
		{
			System.out.println("Enter the marks");
			String marks = sc.next();
			
			
			if(marks.equals("stop"))
			{
				System.out.println("Executed success");
				break;
			}
			
			int m = Integer.parseInt(marks);
			
			if(m < 0)
			{
				System.out.println("you entered -ve marks , please enter marks again ");
				continue;
			}
			
			else
			{
				totalmarks = totalmarks + m;
				count++;
			}
			
			
		}while(true);
		
		
		
		System.out.println("Total marks scored by student  " + totalmarks);
		
		if(count > 0)
		{
		  int avgMarks = totalmarks / count;
		  System.out.println(avgMarks);		
		}
		
		
		
		
		
		
	}
}