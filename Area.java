import java.io.*;
import java.lang.*;
import java.util.*;

class Area 
{
    int length, breadth;

    void set(int l, int b)
    {
        length = l;
        breadth = b;
    }

    int getArea()
    {
        return length * breadth;
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int l = sc.nextInt();

        System.out.print("Enter breadth: ");
        int b = sc.nextInt();

        Area a = new Area();
        a.set(l, b);

        System.out.println("Area of Rectangle = " + a.getArea());
    }
}


