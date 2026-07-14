
package OrderManagement;
import java.util.Scanner;
public class OrderStatusTracking 
{
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        while (true) 
        {

            System.out.println("\n--- Order Status Tracking ---");
            System.out.println("1. Show Order Status");
            System.out.println("2. Check if Order is Completed");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();


            switch (choice) 
            {

                case 1:
                    System.out.print("Enter Order Status (PLACED/SHIPPED/DELIVERED/CANCELLED): ");

                    OrderStatus status = OrderStatus.valueOf(sc.next().toUpperCase());

                    switch (status) 
                    {

                        case PLACED:
                            System.out.println("Order is placed successfully");
                            break;

                        case SHIPPED:
                            System.out.println("Order has been shipped");
                            break;

                        case DELIVERED:
                            System.out.println("Order delivered successfully");
                            break;

                        case CANCELLED:
                            System.out.println("Order has been cancelled");
                            break;
                    }
                    break;


                case 2:
                    System.out.print("Enter Order Status (PLACED/SHIPPED/DELIVERED/CANCELLED): ");

                    status = OrderStatus.valueOf(sc.next().toUpperCase());

                    if (status == OrderStatus.DELIVERED) 
                    {
                        System.out.println("Order is Completed");
                    }
                    else 
                    {
                        System.out.println("Order is Not Completed");
                    }
                    break;


                case 3:
                    System.out.println("Exiting Order Tracking System...");
                    sc.close();
                    return;


                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
    
}
