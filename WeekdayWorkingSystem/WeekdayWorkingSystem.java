
package WeekdayWorkingSystem;

import java.util.Scanner;
public class WeekdayWorkingSystem 
{
    public static void main(String[] args) 
    {
        Scanner sc= new Scanner(System.in);
        WeekDay wd;
        while(true)
        {
            System.out.println("\n--- Weekday Working System ---");
            System.out.println("1. Check if day is Working Day");
            System.out.println("2. Check if day is Weekend");
            System.out.println("3. Display All Days");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch(choice)
            {
                case 1:
                {
                    System.out.println("enter the weekday");
                    wd=WeekDay.valueOf(sc.next().toUpperCase());
                    if(wd==WeekDay.SATURDAY || wd==WeekDay.SUNDAY)
                    {
                        System.out.println("HOLIDAY");
                        
                    }
                    else
                    {
                        System.out.println("WORKING DAY");
                    }
                    
                }
                case 2 :
                {
                     System.out.print("Enter day: ");
                    wd = WeekDay.valueOf(sc.next().toUpperCase());

                    if (wd== WeekDay.SATURDAY || wd == WeekDay.SUNDAY) {
                        System.out.println(wd + " is Weekend");
                    } 
                    else {
                        System.out.println(wd + " is not Weekend");
                    }
                    break;
                }
                case 3:
                {
                      System.out.println("Days of the Week:");

                    for (WeekDay d : WeekDay.values()) {
                        System.out.println(d);
                    }
                    break;
                }
                case 4:
                {
                     
                    System.out.println("Exiting Program...");
                    sc.close();
                    return;

                }
            }
        }
        
        
    }
    
}
