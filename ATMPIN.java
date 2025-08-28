import java.util.*;


public class ATMPIN
{
public static void main(String s[])
{

int count=0;

Scanner sc = new Scanner(System.in);

int originalpass = 1111;


 do
 {

  

  System.out.println("Enter the guessing Password");

  
  int guesspass = sc.nextInt();


  if(originalpass == guesspass)
  {
    System.out.println("Access granted");
    break;
  }

  count++;

 }while(count < 3);


 if(count == 3)
  {
    System.out.println(" attempts are over card blocked");
  }




}

}