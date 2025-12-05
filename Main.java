
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        //Write code here
        // String message = "    Hello World!!!"+"Good morning     ";
        // Boolean check = message.startsWith("Hello");
        // System.out.println(check);

        // System.out.println(message.length()+message);

        // System.out.println(message.indexOf("o"));

        // System.out.println(message.replace("!","*"));

        // System.out.println(message.toUpperCase());

        // System.out.println("Hello \"Pep\""+"\nHi\\"+message.trim());

        // int[] numbers = new int[5];
        // int [] numbers = {5, 2, 4, 5, 3};
        // numbers[0]=1;
        // numbers[1] = 2;
        // Arrays.sort(numbers);
        // String array = Arrays.toString(numbers);
        // System.out.println(array);

        // //int [][]numbers = new int[2 rows][3 columns]
        // int [][] numbers = { {2,2,3},{4,5,6}};
        // numbers[0][0]= 1;
        // String array = Arrays.deepToString(numbers);
        // System.out.println(array);

        //PI is constant and caps
        // final float PI = 3.14F;
        // double result = (double)10 /(double)3;
        // result++;
        // System.out.println(result);
        // System.out.println("byte > short > int > long > float > double")

        // String x = "1.1";
        // double x_new = Double.parseDouble(x);
        // double y = x_new +2;
        // System.out.println(y);

        // int result = Math.round(1.1F);
        // System.out.println(result);

        // int randNum = (int)(Math.random() * 10);
        // System.out.println(randNum);

        // //-----------------CURRENCY-----------------
        // NumberFormat currency = NumberFormat.getCurrencyInstance();
        // String result = currency.format(12345.677);
        // System.out.println(result);

        // //-----------------PERCENT-----------------
        // String percentage = NumberFormat.getPercentInstance().format(0.1);
        // System.out.println(percentage);
        Scanner scanner = new Scanner(System.in);
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.println("Your name is "+name);
    }
}
