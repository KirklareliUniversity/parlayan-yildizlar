package utils; //tüm sınıflar aynı paket altında toplanıyor

/**
 * genel yardımcı fonksiyonlarını içeren sınıf
 * utility adlı arayüzden implement yapıyoruz. yani arayüzü uyguluyoruz
 * arayüzde bulunan metodu zorunlu olarak burada override ettik. yani printInfo metodunu
 * random sayı üretme ve şuanki zamanı gösterme metotları da varrr
 * saat:dakika:saniye formatında şuanki zaman gösteriliyo. java.time.LocalTime sınıfı ile
 * Math sınıfından random metodu ile rastgele sayı üretiliyor
 * max-min+1 => bu üretilecek sayının genişliği, +min => başlangıcı min’den başlatır, (int) => tam sayıya dönüştürür
 */
public class helper implements utility {
    private String author = "Tugba";

    /**
     * Yazar bilgisini döndüren getter metodu.
     * @return yazar adı
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Yazar bilgisine dışarıdan yeni değer atamak için setter metodu.
     * @param author yeni yazar adı
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    
    @Override
    public void printInfo() {
        System.out.println("Utility library helper calisiyior");
    }
    
    public int randomNumber(int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }
    
    public void showCurrentTime() {
        System.out.println("Su anki saat: " + java.time.LocalTime.now());
    }
}
