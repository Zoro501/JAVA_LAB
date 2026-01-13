import java.util.Scanner;

public class Age_Input {

    public static void main(String[] args) {

        Scanner console = new Scanner(System.in);

        System.out.print("Enter your age: ");

        int age = console.nextInt();

        System.out.println("Your age is: " + age);

    }

}
