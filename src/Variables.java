public class Variables {
    public static void main(String[] args) {
        //Declaration
        int age = 20;
        int year = 1980;
        int quantity = 1;

        double weight = 195.78;
        double gpa = 1.92;
        double salary = 20000.00;

        char grade = 'A';
        char gender = 'M';
        char currency = '$';

        boolean isStudent = true;
        boolean forSale = true;
        boolean isOnline = true;

        String name = "Justin Noelizaire";
        String food = "pizza";
        String email = "fake123@gmail.com";
        String car = "Mustang";
        String color = "red";

        String Goat = "LeBron Raymone James";
        int Console = 5;
        double legs = 30.5;
        char Cops = 'F';
        boolean isTrumpCool = false;


        System.out.println("Your choice is a " + color + " " + year + " " + car);
        System.out.println("The price is: " + currency + salary);

        if(forSale){
            System.out.println("There is a " + car + " for sale");
        }
        else{
            System.out.println("The " + car + " is not for sale");
        }
    }
}
