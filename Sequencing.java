 import java.util.Scanner; 

 

public class Sequencing { 

    public static void main( String[] args ) { 

 

        Scanner keyboard = new Scanner(System.in); 

 

        double price = 0, salesTax, total; 

 

        System.out.print( "How much is the purchase price? " ); 

        price = keyboard.nextDouble(); 

 

        // FIXED CODE 

        salesTax = price * 0.0825; 

        total = price + salesTax; 

 

        System.out.println( "Item price:\t" + price ); 

        System.out.println( "Sales tax:\t" + salesTax ); 

        System.out.println( "Total cost:\t" + total ); 

 

        // STUDY DRILL ANSWERS 

        // 1. If you remove = 0 before price gets a value, the program gives an error. 

        // 2. Moving the formulas after the input fixes the program. 

        // 3. After moving the formulas, removing = 0 no longer causes an error. 

    } 

} 