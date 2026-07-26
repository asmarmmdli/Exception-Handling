import java.util.InputMismatchException;
import java.util.Scanner;

public class AgeCalculator {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Yaşınızı daxil edin:");

        try{
            int age = input.nextInt() + 1;
            System.out.println("Növbəti il sən " + age + " yaşında olacaqsan.");
        }
        catch (InputMismatchException e){
            System.out.println("Xəta!");
        }
        finally {
            System.out.println("Program bitti.");
        }

    }
}
