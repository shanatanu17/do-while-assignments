import java.util.*;


public class Ecommerce
{
public static void main(String s[])
{

 Scanner sc = new Scanner(System.in);


 int choice;

 int total = 0;
 
 do
  {

    System.out.println("1 . Apple  - 1000 " );
    System.out.println("2 . cloths  - 2000" );
    System.out.println("3 . watch  - 3000");
    System.out.println("4 . laptop  - 4000");
    System.out.println("5 . water bottle - 5000");
    System.out.println("6 . skip ");
    System.out.println("7 . Checkout");

    
   System.out.println(" Enetr a choice ");
   choice = sc.nextInt();


   if(choice ==1 )
    {
       total=total+1000;
    }
   else if(choice == 2)
    {
       total=total+2000;
    }
   else if(choice == 3)
    {
       total=total+3000;
    }
  else if(choice == 4)
    {
       total=total+4000;
    }
 else if (choice == 5)
    {
      total=total+5000;
    }
else if(choice == 6)
   {
     continue;
   }
else if(choice == 7) 
   {
       System.out.println("Total bill made is " + total);
       break;
   }


}while(true);



}

}