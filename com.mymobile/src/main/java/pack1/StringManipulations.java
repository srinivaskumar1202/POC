package pack1;

import java.util.Random;
import java.util.Scanner;

import net.bytebuddy.utility.RandomString;

public class StringManipulations {

	
		public static void assignment1()
		{
			String inputString = "hi grapes is good apple is great ORANGE is fruit MAngo and AppLE";
			
			String fruits[] = inputString.split(" ");
			
			for(String fruit : fruits)
			{
				if(fruit.equalsIgnoreCase("Apple") || fruit.contains("grapes") || 
						fruit.equalsIgnoreCase("Apple") || 
						fruit.equalsIgnoreCase("Mango") || fruit.equalsIgnoreCase("orange"))

				{
					System.out.println(fruit);
				}
			}
		}
	
		
		public static void assignment2()
		{
			String msg = "today class is completed";
			String s2[] = msg.split(" ");
			
			for(String var1 : s2)
			{
				System.out.println(var1.toLowerCase() + "  " +  var1.toUpperCase() +  "  " + var1.length());
			}
		}
		
		public static void assignment3()
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your name");
			String name = sc.next();
			int lengthOfName = name.length();
			System.out.println("Number of characters are :" +lengthOfName);
			for(int i=0 ; i<lengthOfName ; i++)
			{
				char c = name.charAt(i);
				if(c=='A' || c=='a' || c=='e' || c=='E' || c=='i' || c=='I' ||c=='o' || c=='O' ||c=='u' || c=='U' )
				{
					System.out.println("Vowels are :"  +c);
					
				}
				else
				System.out.println("Consonents are :"  +c);
			}
		}
	
		
		public static void assignemnt31()
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your name");
			String name = sc.next();
			int lengthOfName = name.length();
			System.out.println("Number of characters are :" +lengthOfName);
			StringBuffer buffer = new StringBuffer();
			StringBuffer buffer1 = new StringBuffer();
			StringBuffer vowel=null;
			StringBuffer consonant=null;
			for(int i=0 ; i<lengthOfName ; i++)
			{
				char c = name.charAt(i);
				if(c=='A' || c=='a' || c=='e' || c=='E' || c=='i' || c=='I' ||c=='o' || c=='O' ||c=='u' || c=='U' )
				{
					
						 vowel = buffer.append(c);
				}
				else
				{
					consonant = buffer1.append(c);
				}
			
			
		}
		
		System.out.println("Vowels are : " +vowel);
		System.out.println("Consonants are : " +consonant);
		
		}
	
		public static void assignemnt4()
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your name");
			String name = sc.next();
			int lengthOfName = name.length();
			System.out.println("Number of characters are :" +lengthOfName);
			StringBuffer buffer = new StringBuffer();
			StringBuffer buffer1 = new StringBuffer();
			StringBuffer vowel=null;
			StringBuffer consonant=null;
			String xy ;
			for(int i=0 ; i<lengthOfName ; i++)
			{
				char c = name.charAt(i);
				if(c=='A' || c=='a' || c=='e' || c=='E' || c=='i' || c=='I' ||c=='o' || c=='O' ||c=='u' || c=='U' )
				
				{		
					
						
						vowel = buffer.append(c);
						
						
				}	
					
				else
				{
					consonant = buffer1.append(c);
				}
			
			
		}
		
		System.out.println("Vowels are : " +vowel);
		System.out.println("Consonants are : " +consonant);
		
		System.out.println("---------" + vowel.length());
		int a=0;
		for(int j=0 ; j<vowel.length()/2 ; j++)
		{
			for(int k=j+1 ; k<=vowel.length();k++)
			{
			System.out.println("+++++++=");
			char xx = vowel.charAt(j);
			System.out.println("char at xx is " +xx);
			if(vowel.charAt(k)==xx)
				
			{
				vowel = vowel.deleteCharAt(j);
				System.out.println(vowel);
				System.out.println("removed vowel is " +vowel);
			}
		}
		}
		
		
		System.out.println("Vowels Duplicate are : " +vowel);
		}
		
	
		
		public static void  assignment5() {
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your name");
			String name = sc.nextLine();
			System.out.println("-------"+name.toLowerCase());
			if(name.toLowerCase().contains("ratan"))
			{
				System.out.println("Ratan is present");
			}
			/*
			 * else if (name.toUpperCase().contains("RATAN")) {
			 * System.out.println("RATAN is present"); }
			 */
			else
			{
				System.out.println("ratan is not Present");
			}
			
			
		}
		
		
		
		public static void  assignment6()
		{
				Scanner sc = new Scanner(System.in);
				String input = sc.next();
				System.out.println("Enter the Alphabets which wants sums of UNICODE value");
				int sum=0;
				
				for(int i=0 ; i<input.length() ; i++)
				{
					char alp = input.charAt(i);
					
					int x = (int)alp;
					sum = sum+x;
					
				}
				System.out.println("Sum of Alp " + sum);
				
		}
		
		
		public static void assignment7()
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the string with numbers");
			String input = sc.next();
			System.out.println("------" +input.length());
			int sum=0;
			for(int i=0 ; i<input.length();i++)
			{
				char num1 = input.charAt(i);
				int[] num = new  int[num1];
				
				
			}
			System.out.println("Sum of numbers is "+sum);
		}
		
		

		
		public static void assignment8()
		{
			String data = "hi ratan sir ratan sir good ratan sir great ratan ratan ratan ratan rata";
			
			String names[]=data.split(" ");
			int count=0;
			for(String name : names )
			{
				if(name.equalsIgnoreCase("Ratan"))
				{
					count++;
				}
			}
			
			System.out.println("Total of number of occurances :" +count);
		}
		
		
		public static void assignment9()
		{
			String name = "rrrarr";
			//System.out.println(name.length());
			
			for(int i= 0 ; i<name.length()-1 ; i++)
			{
				//System.out.println(i);
				if(i<name.length()-2)
				{
					//System.out.println("if " +i);
				if(name.charAt(i)==name.charAt(i+1))
				{
					if(name.charAt(i)!=name.charAt(i+2))
					{
						System.out.println("Occurance of words is " +name.charAt(i));
						
					}
					i++;
				}
				}
				else
				{
					//System.out.println("Else " +i);
					if(name.charAt(i)==name.charAt(i+1))
					{
								System.out.println("Occurance of words is " +name.charAt(i));
					}
					
				}
				//System.out.println(i);
			}
		}
		
		
		public static void assignment10()
		{
			final String FilePath2 = "/home/user/index.html";
			 final String FilePath1 = "/home/user/ratan/anu/durga.jsp";
			 
			 String[] file = FilePath1.split("/");
			 String path="";
			 //System.out.println(file.length);
			 for(String file1 : file)
			 {
				 System.out.println(file1);
				 if(file1.contains("."))
				 {
					 System.out.println("-------" +file1);
					 String[] filenameExt = file1.split("\\.");
					 System.out.println(filenameExt.length);
					 System.out.println("File Name :: " + filenameExt[0]);
					 System.out.println("Extension :: " + filenameExt[1]);

				 }
				 else
				 {
					 path = path+file1+"/";
				 }
			 }
			 
			 System.out.println("Path :" +path);
		}
		
		
		public static void assignment11()
		{
			String[] addr = {"789","madhapur","TS","India"};
			String a="";
			for(String add : addr)
			{
				
				 a = a+ add+","; 
				
			}
			System.out.println(a);
		}
 
		
		public static void assignment14()
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter no. of words you want");
			String userinput1 =sc.nextLine();
			int userinput = Integer.parseInt(userinput1);
			System.out.println("user input is ::::"+userinput);
			String temp="";
			for(int i=0 ; i<userinput ; i++)
			{
				System.out.println("Enter value"+i);
				String val = sc.nextLine();

				 temp = temp+val;
				 System.out.println(val);
			}
			System.out.println("Lenght of String :" +temp.length());
			
			
		}
		
		
		public static void assignment15()
		{
			Random r = new Random();
			
			int num1 = r.nextInt(9);
			
			
		}
		
		
		
		public static void assignment13()
		{
			
			String data="A.Sai Susmitha";
			int j=0;
			char [] data1 = new char[data.length()];			
			
			for(int i=data.length()-1 ; i>=0 ; i--)
			{
			
				data1[j] = data.charAt(i);
				j++;		
			}
	
		  for(char x : data1) 
		  { 
			  System.out.print(x); 
		  }
		  
		  StringBuffer b = new StringBuffer(data);
		  System.out.println(b.reverse());
	}
		
		public static void assignment12()
		{
			int a = 8 , b=9 ;
			b=a+b;
			a=b - a ;
			b= b - a;
			System.out.println("a is " +a);
			System.out.println("b is " +b);
			
			int c = b ;
			b = a ;
			System.out.println( "b is " + c );
			System.out.println( "a is " + b );
			
			
		}
		 
		
		public static void main(String[] args) {

			//assignment1();
			//assignment2();
			//assignemnt3();
			//assignment6();
			//assignment7();
			//assignment8();
			//assignment9();
			//assignment10();
			//assignment11();
			//assignment12();
			//assignment14();
			//assignment15();
			assignment13();
			//assignment12();
		
	}

}
