//Check number is positive , negative and zero

import java.io.*;
import java.lang.*;
import java.util.*;

class Match
{
 public static void main(String [] args)
  {
   int n;
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter the number:");
   n=sc.nextInt();
   
   if(n>0)
   {
     System.out.println(n+ " is positive number");
   }
   else if(n==0)
   {
     System.out.println(n+ " is zero");
   }
   else
   {
     System.out.println(n+ " is negative number");
   }
  }
}