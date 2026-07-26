import java.util.Scanner;

public class ArrayIndexChecker {
    static void main() {
        int[] massiv = {10, 20, 30, 40, 50};
        Scanner input = new Scanner(System.in);
        System.out.println("İndeks daxil edin");

        try{
            int index = input.nextInt();
            System.out.println("Daxil etdiyiniz indeksdəki ədəd: " + massiv[index]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Belə indeks yoxdur.");
        }

    }
}
