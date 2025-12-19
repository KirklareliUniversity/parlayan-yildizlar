package utils; //tüm sınıflar aynı paket altında toplanıyor

/**
 * loglama = çalışma sırasında önemli bilgileri bir yere yazma işlemi demek
 * log mesajlarını konsola yazdıran bir sınıf oluşturduk
 * soyut logger sınıfından miras alıyor işte
 * public erişimli, void türünde bir consoleLogger adlı metot
 * String message ise bu metodun parametresi
 * Kısaca bu dışarıdan bir mesaj alır, bu mesajı konsola yazdırır. log: mesaj
 */
    public class consoleLogger extends logger {
        @Override
        public void log(String message) {
            System.out.println("LOG: " + message);
        }
    }
