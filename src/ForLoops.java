import java.io.IOException;
import java.sql.SQLOutput;
import java.util.Scanner;

public class ForLoops {
    public static void main(String[] args) throws InterruptedException {

        Scanner scanner=new Scanner(System.in);

        System.out.print("How many seconds to countdown from?: ");
        int start = scanner.nextInt();

        for (int i = start; i > 0; i--) {
            System.out.println(i);
            Thread.sleep(1000);
        }

        System.out.println("HAPPY NEW YEAR!");


    }
}
