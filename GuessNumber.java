import java.util.*;

public class GuessNumber
{
public static void main(String s[])
{

 Scanner sc = new Scanner(System.in);

 Random rd = new Random();

 int Originalno = rd.nextInt(100);

 


 do
 { 
 
  System.out.println("Enetr no to guess");
  int Userno = sc.nextInt();

 
  if(Originalno > Userno)
   {
      System.out.println("too low no enter by you");
      continue;
   }
 else if (Originalno < Userno)
   {
      System.out.println("too high no enter by you ");
      continue;
   }
 else
   {
      System.out.println("You guessed it Correctly");
      break;
   }

 }while(true);




}

}