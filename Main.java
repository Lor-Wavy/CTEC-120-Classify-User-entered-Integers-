/******************************************************************************
Name: Marcus Jackson 

Date: 12/1/2022

Description: Create a secure java program that determines whether a number entered is positive, negative,
or zero. The user should enter as many number as they like and when they are done, enter -999 to exit!

*******************************************************************************/
import java.util.*;
public class Main
{ // open main
    static Scanner console = new Scanner(System.in);
    
    static final int Sentinall = -999;
    
	public static void main(String[] args) { // open class
	    
    
    
    // Declare the variables
    
    int number;
    
    // secure the code 
    
    try
    {
    
    
    System.out.println("Please eneter a number and we will determine if it is positive, negative, or zero");
    
    number = console.nextInt();
    
    
    while (number != Sentinall)
    { // open while
        
    if (number > 0)  
    { // open if 
        
        System.out.println("The number is Positive");
            
    } // close if 
    
    if (number < 0)
    { // open if 2
    
        System.out.println("The number is Negative");
        
    } // close if 2
    
    
    if (number == 0)
    {
        System.out.println("The number is Zero");
    }    
    
        System.out.println("Enter another number and -999 is to exit!");
        
        number = console.nextInt();
        
        
    } // close while
    
    
        System.out.println("You have gotten out the loop");
    
    
	    
    } // close try block
    
    catch (ArithmeticException aeRef)
    { // open catch 1
        System.out.println("The number you picked is too large");
    } // close catch 1
    
    catch (InputMismatchException imeRef)
    { // open catch 2
        System.out.println("The Variable you've enter is wrong");
        
        System.out.println("Please try again");
    } // close catch 2
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    

	} // close class
} // close main 
