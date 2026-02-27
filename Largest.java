//large among three

import java.io.*;
import java.lang.*;
import java.util.*;

class Largest
{
 public static void main (String [] args)
 {
  int a,b,c;
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the three values: ");
  a=sc.nextInt();
  b=sc.nextInt();
  c=sc.nextInt();
  
  if(a>b && a>c)
  {
   System.out.println(a+ "is greatest");
  }
  else if(b>c)
  {
   System.out.println(b+ "is greatest");
  }
  else
  {
   System.out.println(c+ "is greatest");
  }
  
 }
}