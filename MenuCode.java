import java.util.*;


public class MenuCode
{
public static void main(String s[])
{

 Scanner sc = new Scanner(System.in);

String st;

  
 do
 { 


 
 System.out.println(" 1 . Add");
 System.out.println("2  .subtract");
 System.out.println("3  .mul");
 System.out.println("4  .division");
 System.out.println("5 . Exit");

 System.out.println("ENetr the choice");
 int ch = sc.nextInt() ;


 System.out.println("Enetr 2 values");
 int a = sc.nextInt();
 int b=sc.nextInt();

 


 if(ch == 1)
  {
    System.out.println("a+b = " + (a+b));
  }

 else if(ch == 2)
  {
    System.out.println("a-b = " + (a-b));
  }

 else if(ch == 3)
  {
    System.out.println("a*b = " + (a*b));
  }

 else if(ch == 4)
  {
    System.out.println("a/b = " + (a/b));
  }

 else if(ch == 5)
 {
   break;
 }

 else
  {
     System.out.println(" Invalid choice ");
     continue;
  }
 
 
 System.out.println();


 }while(true);





}


}