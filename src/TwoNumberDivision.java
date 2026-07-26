import java.util.InputMismatchException;
import java.util.Scanner;

public class TwoNumberDivision {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("İki ədəd daxil edin:");

        try{
            System.out.print("B irinci ədəd:");
            int num1 = input.nextInt();
            System.out.print("İkinci ədəd:");
            int num2 = input.nextInt();

            System.out.println("Birinci ədədin ikinciyə bölünməsi: " + num1/num2);
        }
        catch (InputMismatchException a){  //sual
            System.out.println("XƏTA! Yalnız ədəd daxil edin, hərf olmaz.");
        }
        catch (ArithmeticException b){
            System.out.println("XƏTA! 0-a bölmə təyin olunmayıb.");
        }
    }
}
