import java.util.*;


public class Train_Ticket_Booking
{
public static void main(String s[])
{
 
  Scanner sc = new Scanner(System.in);

  int seatno;
 
  int arr[] = new int[5];

  System.out.println(" Enter array elements as seat numbers ");
  for(int i = 0; i <5 ; i++) 
   {

     seatno = sc.nextInt();
     arr[i] = seatno;
   }


do{

  // iterate
  
  System.out.println("Enter a seat no to check"); 
  int userseatno = sc.nextInt();

  int flag = 0;


  for(int i=0;i<5;i++)
  { 
    if(userseatno == arr[i])
     {
        flag = 1; 
     } 
  }


  if(flag == 1)
   {
       System.out.println("Seat is already book");
       System.out.println("Choose another seat no");
       continue;
   }

 if(flag == 0)
  {
     System.out.println("Valid choice for seat booking ");
     System.out.println("Your seat is booked ");
     break;
  }



 }while(true);
  





}

}