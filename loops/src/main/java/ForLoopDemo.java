public class ForLoopDemo {

    public static void main(String[] args) {

        for (int i=0; i < 100; i++) {
            System.out.println("Hello World");
        }

        for (int i=1; i <= 5; i++) {
            System.out.println("Counter: " + i);
        }

        for (int i=0; i <= 20; i=i+5) { //fori
            System.out.println("Counter: " + i);
        }

        for (int i = 5; i >= 0  ; i--) {
            System.out.println("Counter: " + i);
        }
    }
}
