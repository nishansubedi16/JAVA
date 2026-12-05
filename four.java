import java.util.Random;
public class four {
    public static void main(String[] args) {
        Random r1 = new Random();
        int[] rArray = new int[4];
        rArray[0] = r1.nextInt(4);
        rArray[1] = r1.nextInt(4);
        rArray[2] = r1.nextInt(4);
        rArray[3] = r1.nextInt(4);
        for (int i = 0; i < 4; i++) {
            rArray[i] = r1.nextInt(4);

        }
        for (int i = 0; i < 4; i++) {
            System.out.print(rArray[i] + " ");
        }

    }
}
