import java.util.Scanner;

public class Practical1ABMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weight = sc.nextDouble() * 0.45359237; // convert to kg

        System.out.print("Enter height in inches: ");
        double height = sc.nextDouble() * 0.0254; // convert to meters

        double bmi = weight / (height * height);
        System.out.printf("Your BMI is: %.2f\n", bmi);

        if (bmi < 18.5) System.out.println("You are Underweight.");
        else if (bmi < 25.0) System.out.println("You are Normal weight.");
        else if (bmi < 30.0) System.out.println("You are Overweight.");
        else System.out.println("You are Obese.");

        sc.close();
    }
}
 
    

