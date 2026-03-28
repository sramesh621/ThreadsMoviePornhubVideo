package sramesh621.ttcusm.illiterotard;

import java.io.Scanner;
import java.io.File;
import java.io.IOException;

public class ThreadsPornMain
{
     
     public ThreadsPornMain()
     {
     }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(new File(args[0]));
        PornVideoAI pornVideoAI = PornVideoAI();
        pornVideoAI.writeToFile(sc);
    }
}
