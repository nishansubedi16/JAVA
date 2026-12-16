//Throw Statement
//-It is used to create and throw exception explicity.
//-It is commonly used in validation method when caller suplies an invalid inputs.


public class Validation {

    public static void setAge(int age) {

        if (age < 0 || age > 100) {
            throw new IllegalArgumentException("Invalid Age: " + age);
        }

        System.out.println("Valid Age: " + age);
    }

    public static void main(String[] args) {

        try {
            setAge(15);
            setAge(150);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

