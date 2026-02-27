//Even or odd

import java.io.*;
import java.lang.*;
import java.util.*;

class Evenodd
{
 public static void main(String [] args)
  {
   int n;
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter number to check is even or odd: ");
   n=sc.nextInt();

   if(n%2==0)
   {
     System.out.println(n+ " is even number");
   }
   else
   {
     System.out.println(n+ " is odd number");
   }
  }
}