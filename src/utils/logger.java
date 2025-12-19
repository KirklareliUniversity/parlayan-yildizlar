package utils; //tüm sınıflar aynı paket altında toplanıyor

/**
 * loglama işlemleri için soyut bir sınıf oluşturduk.
 * tüm alt sınıflar, mutlaka public abstract void log metodunu uygulamak zorunda
 * ikinci metodu ise zaman damgası (timestamp) içeren log mesajını yazdırmak için tanımladık
 * java.time.localdatetime.now => hem tarih hem saat bilgisini veriyor
 */
public abstract class logger {
    public abstract void log(String message);
    public void logWithTimestamp(String message) {
        System.out.println("[" + java.time.LocalDateTime.now() + "] " + message);
    }
}
