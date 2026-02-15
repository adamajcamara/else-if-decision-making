public class ElseIf {
    public static void main(String[] args) {

        int scores = 10;

        if (scores >= 80) {
            System.out.println("A");
        } else if (scores >= 70) {
            System.out.println("B");
        }
        else if (scores >= 40){
            System.out.println("C");
        }
        else {
            System.out.println("You failed");
        }
    }
}