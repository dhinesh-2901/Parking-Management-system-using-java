import java.util.*;
public class parking {
    String[] park(String[] shed)
    {
        int p = 1;
                for (int i = 0; i < shed.length; i++) {
                    if (shed[i] == null) {
                        System.out.print("Enter the car number : ");
                        Scanner sc=new Scanner(System.in);
                        String x = sc.nextLine();
                        shed[i] = x;
                        p = 0;
                        System.out.println("Your vehicle is parked :" + x);
                        break;
                    }
                }
                if (p == 1) {
                    System.out.println("There is no parking space");
                }
        return shed;
    }
}
