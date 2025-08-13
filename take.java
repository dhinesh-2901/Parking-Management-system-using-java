import java.util.*;
public class take {
    
    String[] taking(String[] shed)
    {
        System.out.print("Enter the car number : ");
        Scanner sc=new Scanner(System.in);
        String m=sc.nextLine();
        boolean count=true;
        for (int i = 0; i < shed.length;i++) {
            if (shed[i] != null && shed[i].equals(m)) {
                System.out.println("Your vehicle is moved from parking :" + shed[i]);
                shed[i] = null;
                count=false;
                break;
            }
        }
        if(count)
        {
            System.out.println("Vehicle is not found");
        }
        return shed;
    }
}
