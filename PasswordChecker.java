import java.util.*;


public class PasswordChecker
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

   String password = sc.nextLine();

     if(password == "quit")
     {
         System.out.println(" you want to end Entering ");
         break;
     }
     int pass = Integer.parseInt(password);


     if(pass.length() <= 6)
   {
      System.out.println(" Entered password is less than 6 characters");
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