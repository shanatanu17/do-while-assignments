import java.util.*;


public class PasswordChecker_Correct
{

public static void main(String s[])
{

  Scanner sc = new Scanner(System.in);
  
  int i=1;

 String check = "quit";

 
 do
 { 
  i = i+1;

   System.out.println(" Enter the password ");

   String password = sc.next();

     if(password.equals("quit"))
     {
         System.out.println(" Exited Successfully ");
         break;
     }
	 
     if(password.length() < 6)
	 {
		 System.out.println("Enter some big password");
		 continue;
	 }
    
  else
   {
     System.out.println(" password accepted ");
     break;
   }

    
 
 
 
 }while(i < 5);




}


}