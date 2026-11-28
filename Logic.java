
public class Logic {
    public static void main(String[] args) {
        int x = 5;
        int y = 20;
        if (x > 3 && y % 5 == 0) {
            System.out.println("true");
        }
        if (true && true) {
            if (true) {
                System.out.println("true");
            }
        }
        if (x > 3 || y % 5 != 0) {
            System.out.println("true");
        }
        if (!(x < 3)) {
            System.out.println("true");
        }
    }
}
