import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisionByHundred {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Ədəd daxil edin:");
        try {
            double num = input.nextInt();
            System.out.println("Nəticə: " + num/100);
        }
        catch (InputMismatchException e){
            System.out.println("XƏTA! Yalnız ədəd daxil edin.");
        }
        finally{
            System.out.println("Program çökmür.");
        }


    }
}
