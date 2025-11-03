# CTEC-120-Classify-User-entered-Integers-
This Java console application uses a sentinel-controlled loop to continuously read and classify integers as positive, negative, or zero. The loop exits only when the user enters the sentinel value, -999. The code is secured with a try-catch block to handle non-numeric input and arithmetic exceptions.

Full Description of how the code works.
_____________________________________________

Main Functionality (The Loop)
The core logic of the program is contained within a while loop that continues until a specific sentinel value is entered.

Sentinel Value: The program defines a constant, Sentinall, set to -999. This number acts as the exit command for the user.

Repetition: The program continuously prompts the user to enter a number and then performs a classification check.

Conditional Logic: Inside the loop, a series of independent if statements determines the classification:

if (number > 0): Prints "The number is Positive".

if (number < 0): Prints "The number is Negative".

if (number == 0): Prints "The number is Zero".

Once the user enters -999, the while loop terminates, and a final message, "You have gotten out the loop," is printed.

Security and Error Handling
The entire input and processing routine is wrapped within a try-catch block, which is included to "secure the code" against runtime failures:

InputMismatchException: This is the most practical exception caught. It handles cases where the user inputs non-integer characters (like text or symbols) instead of a number, printing a message and asking the user to try again.

ArithmeticException: This is included to catch potential arithmetic errors, although it is less likely to be triggered by standard integer input in this program.

Code Structure: The use of try-catch around the main application logic is a good practice for building secure and robust applications that don't crash when encountering unexpected input.
