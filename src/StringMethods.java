public class StringMethods {
    public static void main(String[] args) {

       String name = "Justin  Noelizaire";

       //int length = name.length();
       //char letter = name.charAt(2);
       //int index = name.indexOf(" ");
       //int lastIndex = name.lastIndexOf("o");

       //name = name.toUpperCase();
       //name = name.toLowerCase();
        //name = name.trim();
       // name = name.replace("o", "a");


//if(name.isEmpty()){
    //System.out.println("The name is empty");
//}
//else{
   // System.out.println("Hello " + name);
//}

        if(name.equalsIgnoreCase("pasword")){
            System.out.println("Your name can't be password");
        }
        else{
            System.out.println("Hello " + name);
        }
    }
}
