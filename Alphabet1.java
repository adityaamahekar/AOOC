//Write a Java program to arrange 10 names in alphabetical order.

import java.io.*;
import java.lang.*;
import java.util.*;

class Alphabet1
{
 public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        String name[] = new String[10];

        System.out.println("Enter 10 names:");

        for(int i = 0; i < 10; i++)
        {
            name[i] = sc.nextLine();
        }

        Array.sort(name);

        System.out.println("\nNames in Alphabetical Order:");

        for(int i = 0; i < 10; i++)
        {
            System.out.println(name[i]);
        }
    }
}