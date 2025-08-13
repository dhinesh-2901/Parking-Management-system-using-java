import java.util.*;

public class car {
    public static void main(String[] args) {
        String[] shed = new String[10];
        Scanner sc = new Scanner(System.in);
        find pp=new find();
        parking ppp=new parking();
        take ttt=new take();
        while (true) {
            System.out.println("1. Parking the Vehicle in shed");
            System.out.println("2. Take the vehicle from shed");
            System.out.println("3. Find that there is a parking space or not");
            System.out.println("4. Exit");
            System.out.print("Enter your choice :");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 3) 
            {
                pp.ttt(shed);
            }
            else if (choice == 1) 
            {
                ppp.park(shed);

            }
            else if (choice == 2) 
            {
                ttt.taking(shed);
            } else if (choice == 4) {
                break;
            } 
            else if(choice==5)
            {
                for(int i=0;i<shed.length;i++)
                {
                    System.out.println(shed[i]);
                }
            }
            else {
                System.out.println("Enter the valid number");
            }
            System.out.println();

        }
        sc.close();
    }
}