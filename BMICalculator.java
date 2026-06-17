import java.util.Scanner; 

 

public class BMICalculator { 

    public static void main( String[] args ) { 

 

        Scanner keyboard = new Scanner(System.in); 

 

        double feet, inches, pounds; 

        double totalInches, meters, kilograms, bmi; 

 

        System.out.print( "Your height (feet only): " ); 

        feet = keyboard.nextDouble(); 

 

        System.out.print( "Your height (inches): " ); 

        inches = keyboard.nextDouble(); 

 

        System.out.print( "Your weight in pounds: " ); 

        pounds = keyboard.nextDouble(); 

 

        totalInches = (feet * 12) + inches; 

 

        meters = totalInches * 0.0254; 

 

        kilograms = pounds * 0.453592; 

 

        bmi = kilograms / (meters * meters); 

 

        System.out.println( "Your BMI is " + bmi ); 

    } 

} 