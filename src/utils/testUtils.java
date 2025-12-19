package utils; //tüm sınıflar aynı paket altında toplanıyor

/**
 * kodların çalışıp çalışmadığına dair bir test sınıfı oluşturduk
 * main sınıfında nesne oluşturduk ve nesne üzerindeen metotlara ulaştık
 */
public class testUtils {
    public static void main(String[] args) {
        
        System.out.println("---- helper sinifi testi ----");
        helper helper1 = new helper();
        helper1.printInfo();
        helper1.showCurrentTime();
        System.out.println("Rastgele sayi: " + helper1.randomNumber(1, 10));
        
        System.out.println("---- logger sinifi testi ----");
        consoleLogger logger = new consoleLogger();
        logger.log("Bu bir test logudur.");
        logger.logWithTimestamp("Zaman damgali log mesaji");
        
        System.out.println("---- encapsulation ----");
        System.out.println("Mevcut author: " + helper1.getAuthor());
        // 2. Setter kullanarak yeni bir author bilgisi set ediyoruz
        helper1.setAuthor("Beyza");
        // 3. Yeni değerin uygulanıp uygulanmadığını tekrar getter ile kontrol ediyoruz
        System.out.println("Yeni author: " + helper1.getAuthor());
    }
}
