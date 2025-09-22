import java.util.Scanner;

public class StringInputDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("What's your favorite color? ");

        String theColor = scanner.nextLine();
//        System.out.println("Your favorite color is " + theColor);

        System.out.print("What's your favorite hobby? ");

        String theHobby = scanner.nextLine();

        System.out.println("Your favorite color is " + theColor);
        System.out.println("Your favorite hobby is " + theHobby);

        //close to release resources and prevent resource/memory leaks
        scanner.close();
    }
}
