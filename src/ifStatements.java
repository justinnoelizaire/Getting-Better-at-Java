import java.util.Scanner;

public class ifStatements {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

    String name;
    int age;
    boolean isStudent;

        System.out.println("Enter your name: ");
        name = scanner.nextLine();

        if(name.isEmpty()){
            System.out.println("You didn't enter a name! ");
        }
        else{
            System.out.println("Hello, " + name + "!");
        }

        System.out.print("Enter your age: ");
        age = scanner.nextInt();

        System.out.println("Are you a student (true/false): ");
        isStudent = scanner.nextBoolean();

    if(age >= 65){
        System.out.println("You are a Senior!");
    }
    else if(age >= 18){
        System.out.println("You are an adult");
    }
    else if(age < 0){
        System.out.println("You haven't been born yet!");
    }
    else if(age == 0){
        System.out.println("You are a baby!");
    }
    else{
        System.out.println("You are an child!");
    }

    if(isStudent){
        System.out.println("You are a student!");
    }
    else{
        System.out.println("You are NOT a student!");
    }
    scanner.close();

    }
}
