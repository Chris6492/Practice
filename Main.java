import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		
		/*Scanner s = new Scanner(System.in);
		int x;
		
		do{
			System.out.println("How many numbers you want: ");
			x = s.nextInt();
		}while(x < 1 || x > 8);*/
		
		checkCard();
		
		//IntLinkedList list = new IntLinkedList(10);
	}
	
	public static void makeStairs(int input){
		
		for(int i = 0; i < input; i++){
			for(int j = 0; j <= i; j++){
				System.out.print("#");
			}
			System.out.println();
		}
	}
	
	/*Creating a double pyramid like how you see in the Mario's game
	 *       #  #
	 *      ##  ##
	 *     ###  ###
	 * */
	public static void doubleStair(int input){
		int spaces;
		
		for(int i = 0; i < input; i++){
			//Creating the spacing relative to the total height of the pyramid base on the user input
			spaces = i;
			while(spaces < input){
				System.out.print(" ");
				spaces++;
			}
			//Printing out the first pyramid 
			for(int j = 0; j <= i; j++){
				
				System.out.print("#");
			}
			//Creating a gap between the two pyramid
			System.out.print("  ");
			
			//Printing out the second pyramid
			for(int k = 0; k <= i; k++){
				System.out.print("#");
			}
			System.out.println();
		}
	}
	
	//Check to see if user enter a valid card number
	public static void checkCard(){
		long number = 0;
		int length;
		
		do {
			Scanner in = new Scanner(System.in);
			System.out.println("Enter a 15 digit card number:");
			number = in.nextLong();
			length = String.valueOf(number).length();
		}while(length == 13 && length == 15 && length == 16);
		
		if(number >= 34e13 && number < 35e13 || number >= 37e13 && number < 38e13){
			System.out.println("AMEX");
		}else if(number >= 51e14 && number < 56e14){
			System.out.println("MASTERCARD");
		}else if(number >= 4e15 && number < 5e15 || number >= 4e12 && number < 5e12){
			System.out.println("VISA");
		}
		
		System.out.println("The length is: "+length);
		int num = IterateNum(number);
		System.out.println(num);
		
		//Check validation   
		if(num % 10 == 0){
			//Print out if card number is valid
			System.out.println("VALID");
		}else{
			//Else print out invalid
			System.out.println("INVALID");
		}
	}
	
	//Iterating through the user input and storing every second to last digit and multiplying by 2 and adding to get the total  
	public static int IterateNum(long y){
		int i = 0;
		long digit;
		int sum = 0 ;
		int total = 0;
		
	//Using a while loop to get every second to last digit	
		while(y > 0){
			//Checking to see 
			if(i % 2 == 0){
				//Storing every last digit into a variable and adding it into the sum variable
				sum += y % 10;
			}else{
				//Storing every other digit of the user input
				digit = y % 10;
				//And then multiplying by 2
				digit *= 2;
				//Adding the next digit and the previous digit that was multiplied by 2 and getting the sum then storing it to get the total sum
				total += digit/10 + digit % 10;
			}
			//Iterating to next digit
			y /= 10;
			//Incrementing the variable 
			i++;
		}
		//System.out.println("The total: " + total);
		//System.out.println("The sum: " + sum);
		return sum + total;
	}
	
}
