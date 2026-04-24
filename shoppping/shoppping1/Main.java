package shoppping1;

import java.util.*;
public class Main {

	public static void main(String[] args) {
		
		//  SHOPPING CART PROGRAM
		
		Scanner scanner = new Scanner(System.in);
		
		String item;
		double price;
	     int quantity;
	     char currency ='$';
	     double total;
	     
	     System.out.print("What would you like to buy?:");
	     item = scanner.nextLine();
	     
	     System.out.print("What is the price for each ?:");
	     price = scanner.nextDouble();
	     
	     System.out.println ("How much own do you want?:");
	    quantity = scanner.nextInt();
	    
	    total = price * quantity;
	    
	    
	    System.out.println("\n You have brought  " + "" +  quantity + "" +item + "" + "/s");
	    System.out.println("Your  total is " + "" + currency +"" + total);
        
		scanner.close();

	}

}
