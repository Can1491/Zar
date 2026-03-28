package Zar;
import java.util.Random;
import java.util.Scanner;

public class Zar 
{
	public static int zarAt(Random random) 
{
        return random.nextInt(6) + 1; // rastgele zar ve zarın maksimum gelebileceği sayı
}
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int oyuncuPuani = 0; // Başlangıç puanımız
        int bilgisayarPuani = 0; // Bilgisayar başlangıç puanı
        final int HEDEF_PUAN = 20; // Hedef puan "20 olan kazanır"

        System.out.println("--- " + HEDEF_PUAN + " Puana Ulaşan Kazanır! ---");
        while (oyuncuPuani < HEDEF_PUAN && bilgisayarPuani < HEDEF_PUAN) 
        {
            System.out.print("\nZar atmak için ENTER'a basın...\n");
            scanner.nextLine();
            // Bizim Sıramız
            int oyuncuZar = zarAt(random);
            System.out.println("Siz " + oyuncuZar + " attınız.");
     
            // 6 attığımızda ekstra 5 puan kazanıyoruz.
            if (oyuncuZar == 6) 
            {
                System.out.println("🔥 MÜKEMMEL! 6 attığınız için +5 BONUS puan!");
                oyuncuPuani += 5;
            }
            // Bilgisayar Sırası
            int bilgisayarZar = zarAt(random);
            System.out.println("Bilgisayar " + bilgisayarZar + " attı.");
            // Bilgisayar 6 attığında ekstra 5 puan kazanıyor.
            if (bilgisayarZar == 6) 
            {
                System.out.println("🤖 Bilgisayar 6 attı ve +5 BONUS puan kazandı!");
                bilgisayarPuani += 5;
            }
            System.out.println("---------------------------------");
            oyuncuPuani += oyuncuZar;
            System.out.println("Toplam Puanınız: " + oyuncuPuani);
            bilgisayarPuani += bilgisayarZar;
            System.out.println("Bilgisayar Toplam: " + bilgisayarPuani);
            System.out.println("---------------------------------");
        }
        oyunuBitir(oyuncuPuani, HEDEF_PUAN);
        scanner.close();
    }
            // Final galibiyet veya mağlubiyet mesajları
    public static void oyunuBitir(int oyuncuPuani, int hedefPuan) 
    {
        if (oyuncuPuani >= hedefPuan) 
        {
            System.out.println("TEBRİKLER! Yarışı siz kazandınız! 🏆");
        } else {
            System.out.println("MAALESEF! Bilgisayar yarışı kazandı. 🤖");
        }
    }

}
