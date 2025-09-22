public class StringDemo {

    public static void main(String[] args) { //psvm + tab

        //add our code here
        String message = "Hello World!";
        String extra = "I love to code!";

        System.out.println(message + " " + extra); //sout + tab

        System.out.println("Length of " + message + " is " + message.length());
        System.out.println("Upper case version of " + message + " is " + message.toUpperCase());
        System.out.println("Lower case version of " + message + " is " + message.toLowerCase());

        String combo = message + " " + extra;
        System.out.println("Combo: " + combo);
        System.out.println("Combo lower: " + combo.toLowerCase());

        String upperVersion = combo.toUpperCase();
        System.out.println("Upper version: " + upperVersion);

        String lowerVersion = combo.toLowerCase();
        System.out.println("Lower version: " + lowerVersion);

    }
}
