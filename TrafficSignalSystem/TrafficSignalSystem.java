
package TrafficSignalSystem;

import java.util.Scanner;
public class TrafficSignalSystem 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
         TrafficSignal signal;
         while(true)
         {
            System.out.println("\n--- Traffic Signal System ---");
            System.out.println("1. Show Signal Meaning");
            System.out.println("2. Check Stop or Go");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            switch(choice)
            {
                case 1:
                {
                    System.out.println("enter the signal(RED,GREEN<YELLOW)");
                    signal=TrafficSignal.valueOf(sc.next().toUpperCase());
                    switch(signal)
                    {
                        case RED:
                            System.out.println("RED - Stop the vehicle");
                            break;

                        case YELLOW:
                            System.out.println("YELLOW - Get ready / Slow down");
                            break;

                        case GREEN:
                            System.out.println("GREEN - Go / Move the vehicle");
                            break;
                        
                    }
                    break;
                }
                case 2 :
                {
                    System.out.println("enter the signal(RED,GREEN<YELLOW)");
                   signal=TrafficSignal.valueOf(sc.next().toUpperCase());
                   if(signal==TrafficSignal.RED)
                   {
                       System.out.println("STOP");
                   }
                   else if(signal==TrafficSignal.YELLOW)
                   {
                       System.out.println("GET READY");
                       
                   }
                   else
                   {
                       System.out.println("GO");
                   }
                    break;
                }
                case 3:
                {
                    System.out.println("Exiting Traffic Signal System...");
                    sc.close();
                    return;

                }
                    
                
            }
             
         }
        
        
    }
    
}
