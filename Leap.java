//leaf year

import java.io.*;
import java.lang.*;
import java.util.*;

class Leap
{
 public static void main(String [] args)
 {
  int year;
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter a year to check weather it is leap year or not:");
  year=sc.nextInt();

  if(year % 4 == 0 && year % 100 != 0 || year % 400 == 0)
  {
   System.out.println(year+ " is a leap year");
  }
  else
  {
   System.out.println(year+ " is not a leap year");
  }
 }
}