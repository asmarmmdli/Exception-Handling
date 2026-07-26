public class FileReaderDemo {

    public static void faylOxu(String ad) throws Exception{
        if (ad == null)  { //sual
            throw new Exception("Fayl adı boş ola bilməz.");
        }
        else {
            System.out.println("Fayl uğurla oxundu: " + ad);
        }
    }

    static void main() {

        try{
            faylOxu("Məlumatlar");
        } catch (Exception e) {
            System.out.println("XƏTA! " + e.getMessage());
        }

        try {
            faylOxu(" ");
        }
        catch (Exception a){
            System.out.println("XƏTA! " + a.getMessage());
        }
    }
}
