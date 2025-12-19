package math;
import java.util.Scanner; 
//Scanner sınıfını import ediyoruz. Böylece kullanıcıdan sayı alabileceğiz.

/**
 * Math paketine ait bir test sınıfı oluşturuyoruz.
 * @author basak
 */
public class testMath {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //Scanner nesnesi oluşturduk kullanıcıdan veri okumak için
        Calculator calc = new Calculator(); //Calculator nesnesi oluşturduk dört işlem yapmamızı sağlayacak

        System.out.println("- Matematiksel Islemler Testi -");
        
        System.out.print("Birinci sayiyi giriniz: ");
        double a = sc.nextDouble(); //Girilen sayıyı double değerinde okur.

        System.out.print("Ikinci sayiyi giriniz: ");
        double b = sc.nextDouble();

        //Hesaplama sonuçlarını ekrana yazdırıyoruz.
        System.out.println(a + " + " + b + " = " + calc.topla(a, b));
        System.out.println(a + " - " + b + " = " + calc.cikar(a, b));
        System.out.println(a + " * " + b + " = " + calc.carp(a, b));

        // Bölme sırasında sıfır hatasını yakalamak için try-catch kullandık çünkü hata sonucu program çökmesin istiyoruz.
        try {
            System.out.println(a + " / " + b + " = " + calc.bol(a, b));
        } catch (ArithmeticException e) {
            System.out.println("Hata: " + e.getMessage());
        }

        System.out.println("\n -Sekiller Testi -");

        // Kullanıcıdan daire ve kare bilgilerini al
        System.out.print("Dairenin yaricapini giriniz: ");
        double yaricap = sc.nextDouble();
        Circle c = new Circle("Pembe", yaricap);
        System.out.println("Dairenin Alani: " + c.alan());
        System.out.println("Dairenin Cevresi: " + c.cevre());

        System.out.print("Karenin kenarini giriniz: ");
        double kenar = sc.nextDouble();
        Square s = new Square("Mavi", kenar);
        System.out.println("Karenin Alani: " + s.alan());
        System.out.println("Karenin Cevresi: " + s.cevre());
    }
}
