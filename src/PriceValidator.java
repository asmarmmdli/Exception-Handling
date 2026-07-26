public class PriceValidator {

    public static void qiymetYoxla(int qiymet){
        if (qiymet<0){
            throw new IllegalArgumentException("Qiymət mənfi ola bilmez.");
        }
        else {
            System.out.println("Qiymət düzgündür.");
        }
    }

    static void main() {

        try{
            qiymetYoxla(50);
        }catch (IllegalArgumentException a){
            System.out.println("XƏTA! " + a.getMessage());
        }

        try{
            qiymetYoxla(-10);
        }catch (IllegalArgumentException b){
            System.out.println("XƏTA! " + b.getMessage());
        }

    }
}
