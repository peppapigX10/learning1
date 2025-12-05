import java.text.NumberFormat;
import java.util.Scanner;

public class MainTwo {
    public static void main(String[] args) {
        // boolean hasHighIncone = true;
        // boolean hasGoodCredit = true;
        // boolean hasCriminalRecord = true;
        // boolean isEligible = hasHighIncone || hasGoodCredit && !hasCriminalRecord;
        // System.out.println(isEligible);
        
        // int temp = -1;
        // if (temp > 30) {
        //     System.out.println("It's a hot day");
        //     System.out.println("Drink water");
        // } else if (temp > 20 )
        //     System.out.println("Beautiful day!");
        // else 
        //     System.out.println("Cold day");

        // int income = 120_100;
        // String className = income > 100_000 ? "First" : "Economy";
        
        // String role = "admin";
        // switch (role) {
        //     case "admin":
        //         System.out.print("Your are a admin");
        //         break;
        //     case "moderator":
        //         System.out.print("You're a moderator");
        //         break;
        //     default:
        //         System.out.println("You're a guest")
        // }

        // Scanner scanner = new Scanner(System.in);
        // System.out.print("Number: ");
        // int number = scanner.nextInt();

        // if (number%5 ==0) {
        //     if (number%3 ==0)
        //         System.out.println("FizzBuzz");
        //     else
        //         System.out.println("Fizz");
        // }
        
        // for (int i = 0; i <5; i++) 
        //     System.out.println("Hello World");
        // Scanner scanner = new Scanner(System.in);

        // String input = "";
        // while (true) {
        //     System.out.print("Input: ");
        //     input = scanner.next().toLowerCase();
        //     if (input.equals('pass'))
        //         continue;
        //     if (input.equals("quit)"))
        //         break;    
        //     System.out.println("input");
            
        // }

        // do { 
        //     System.out.print("Input: ");
        //     input = scanner.next().toLowerCase();
        //     System.out.println("input");
        // } while (!input.equals('quit)'));
        String[] fruits = {"apple", "mango", "orange"};

        for (int i=0; i<fruits.length; i++)
            System.out.println(fruits[i]);
    }
}
