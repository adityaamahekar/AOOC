//vowel 

import java.io.*;
import java.lang.*;
import java.util.*;

class Vowelconc
{
 public static void main(String [] args)
 {
  char ch;
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter a character: ");
  ch=sc.nextCharacter();

  if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
   {
      System.out.println(ch+ " is a vowel.");
   } 
  else 
   {
      System.out.println(ch+ " is a consonant.");
   }
 }
}