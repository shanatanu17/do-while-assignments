import java.util.*;


public class Email_Address_Correct
{
public static void main(String s[])
{
  Scanner sc = new Scanner(System.in);



do{
  
  System.out.println(" Enter an email to check ");
  String str = sc.nextLine();
  
  if(str.equals("cancle"))
  {
      System.out.println("Exit successfully");
    break;  
      
  }


 System.out.println("String length is " + str.length());

  int flag=0;

  for(int i=0;i <str.length() ; i++)
   { 

     
       
     if(str.charAt(i) == '@')
      {  
         flag = 1;
      }
   }


   if(flag == 1)
    { 
       System.out.println(" @ is present in mail ");
       break;
    } 
   else
    {
      System.out.println("Enter a valid mail '@' is not in mail address" );
      continue;
    }

   

  }while(true);


  




}

}