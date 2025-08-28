import java.util.*;

public class Temperature
{
public static void main(String s[])
{

 Scanner sc = new Scanner(System.in);

 
 do
 {
   System.out.println("Enetr the value for temprature");
   int temp = sc.nextInt();

   if(temp < 0)
    {
      System.out.println(" Invalid reading ");
      continue;
    }
   else
    {
      System.out.println("Temparture is positive");
      System.out.println("so , i end the looping");
      break;
    }

 }while(true);




}

}