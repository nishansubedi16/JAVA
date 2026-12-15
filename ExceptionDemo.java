
class ExceptionDemo {
    public static void main(String[] args) {

        try {
            int[] numbers = {1, 2, 3, 4};
            String s = null;

            int result = 10 / 0;

            System.out.println(numbers[4]);
            s.length();
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Error");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
