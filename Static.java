//Write a Java program to demonstrate the use of static variables, static blocks, and static methods.

import java.io.*;
import java.lang.*;
import java.util.*;

class Static
{
   static int count;
    static
    {
        count = 0;
        System.out.println("Static Block Executed");
    }

    Static()
    {
        count++;
    }

    static void showCount()
    {
        System.out.println("Number of objects = " + count);
    }

    public static void main(String args[])
    {
        Static s1 = new Static();
        Static s2 = new Static();
        
        Static.showCount();
    }
}