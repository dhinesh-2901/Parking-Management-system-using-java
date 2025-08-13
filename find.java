public class find {
    void ttt(String[] shed)
    {
        int p = 0;
                for (int i = 0; i < shed.length; i++) {
                    if (shed[i] == null) {
                        p++;
                    }

                }
                if (p == 0) {
                    System.out.println("The shed is full You cannot park here");
                } else {
                    System.out.println("There is a parking space to park a vehicle");
                }
    }
}
