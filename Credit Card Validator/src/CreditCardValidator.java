import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;



public class CreditCardValidator {

	public static void main(String[] args) throws IOException
	{
		
		customValidator();
		textFileValidator();
		
	}

	public static void customValidator()
	{
		 Scanner userInput = new Scanner(System.in);
		 
		 System.out.println("Give me a number and I will tell you if it is a valid credit card number!");
		 
		 String number= userInput.nextLine();
		 

			String[] tempArray= number.split("");
			
			int[] numberArray= new int[tempArray.length];
			
			for(int i=0; i<tempArray.length; i++)
			{
			
				numberArray[i]=  Integer.parseInt(tempArray[i]);
			
				
				if(i%2==0 && (numberArray[i]*2)<10)
				{
					
					numberArray[i]= (numberArray[i]*2);
					
				}
				
				else if(i%2==0 && (numberArray[i]*2)>9)
				{
					numberArray[i]= (numberArray[i]*2);
					int tempHold=numberArray[i];
					int numReplace=0;
					
					while(tempHold>0)
					{
						int digit = tempHold%10;
						numReplace+=digit;
						tempHold/=10;
						//numReplace+=tempHold;
					}
					numberArray[i]=numReplace;				
					
				}
				else
				{
					
				}
				
			}
			int total=0;
			
			for(int i=0; i<numberArray.length; i++)
			{
				total+=numberArray[i];
			}
		
		if(total%10==0)
		{
			System.out.println(number+" is a potentially valid credit card number.");
		
		}
		else
		{
			System.out.println(number+" is NOT a potentially valid credit card number.");
		}
		 
		 
	}
	
	public static void textFileValidator() throws IOException
	{

		Scanner cardNumbers= new Scanner(new File("CreditCardNumbers.txt"));
		
		int validCounter=0;
		
		while (cardNumbers.hasNext())
		{
			
			
			String line = cardNumbers.nextLine();
			String[] tempArray= line.split("");
			
			int[] numberArray= new int[tempArray.length];
			
			for(int i=0; i<tempArray.length; i++)
			{
			
				numberArray[i]=  Integer.parseInt(tempArray[i]);
			
				
				if(i%2==0 && (numberArray[i]*2)<10)
				{
					
					numberArray[i]= (numberArray[i]*2);
					
				}
				
				else if(i%2==0 && (numberArray[i]*2)>9)
				{
					numberArray[i]= (numberArray[i]*2);
					int tempHold=numberArray[i];
					int numReplace=0;
					
					while(tempHold>0)
					{
						int digit = tempHold%10;
						numReplace+=digit;
						tempHold/=10;
						//numReplace+=tempHold;
					}
					numberArray[i]=numReplace;				
					
				}
				else
				{
					
				}
				
			}
			int total=0;
			
			for(int i=0; i<numberArray.length; i++)
			{
				total+=numberArray[i];
			}
		
		if(total%10==0)
		{
			System.out.println(line+" ---- VALID");
			validCounter++;
		}
		else
		{
			System.out.println(line+" ---- INVALID");
		}
		
		}
		
		System.out.println("There are "+validCounter+" potentially valid credit card numbers listed.");
		
	}
	
	
}
