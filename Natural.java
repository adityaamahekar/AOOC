// print n natural number

import java.io.*;
import java.lang.*;
import java.util.*;

class Natural
{
 public static void main(String [] args)
 {
  int i,n;
  Scanner sc=new Scanner(System.in);
  System.out.println("enter a number :");
  n=sc.nextInt();
  
  System.out.println("");
  for(i=0;i<=n;i++)
  {
   System.out.println(i+" ");
  }
 }
}