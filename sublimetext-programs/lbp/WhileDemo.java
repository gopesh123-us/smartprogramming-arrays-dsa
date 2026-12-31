import java.util.Scanner;

class WhileDemo{
	
	public static void main(String[] args){

		System.out.println("Enter a number (or write quit): ");
		Scanner scanner = new Scanner(System.in);

		while(scanner.hasNextLine()){

			String input = scanner.nextLine();

			if(input.equalsIgnoreCase("quit")){
				break;
			} 
			System.out.println("Your number is: " + input);

			
		}

	}
}