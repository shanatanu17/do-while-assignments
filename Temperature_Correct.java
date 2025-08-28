import java.util.*;

public class Temperature_Correct
{
public static void main(String s[])
{

 Scanner sc = new Scanner(System.in);

 
 do
 {
   System.out.println("Enetr the value for temprature");
   String temp = sc.next();

   if(temp.equals("stop"))
    {
      System.out.println(" Exit Success ");
      break;
    }
   
   int te = Integer.parseInt(temp);
   
   if(te  < 0)
   {
	   System.out.println("You enter -ve temaparature please enter +ve temp");
	   continue;
   }
   else
   {
	   break;
   }


 }while(true);




}

}