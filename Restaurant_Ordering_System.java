import java.util.*;

public class Restaurant_Ordering_System
{
public static void main(String ss[])
 {
	Scanner sc = new Scanner(System.in);
	
	int totalbill = 0;
	
	int flag = 0;
	 
    do
	{
		System.out.println("Menu");
		System.out.println("1 . Apple - 200");
		System.out.println("2 . Banana - 100");
		System.out.println("3 . mango - 300");
		System.out.println("4 . watermelon - 400");
		
		System.out.println(" Enter choice by user ");
		String choice = sc.next();
		
		
		switch(choice)
		{
			
			case "1":totalbill = totalbill + 200;
			break;
			
			case "2":totalbill = totalbill + 100;
			break;
			
			case "3": totalbill = totalbill + 300;
			break;
			
			case "4": totalbill = totalbill+400;
			break;
			
			case "skip":continue;
			
			case "done":
			flag = 1;
			System.out.println("Total bill made is rs " + totalbill);
			break;	
		}
		
		if(flag == 1)
		{
		   break;
		}
		
	}while(flag != 1);
 }
}