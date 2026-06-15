import java.util.Scanner;

public class WhileLoops {
    public static void main(String[] args) {

      Scanner scanner = new Scanner(System.in);

   int number = 0;

   do{
       System.out.println("Enter a number between 1 and 10: ");
       number = scanner.nextInt();
   }while (number < 1 || number > 10);

        System.out.println("You Picked " + number);

        scanner.close();

    }
}
