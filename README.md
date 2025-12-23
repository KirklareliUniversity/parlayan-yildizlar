📦 ParlayanYildizlar Java Utility Library
📌 Proje Tanımı

ParlayanYildizlar, Java programlama dili ile geliştirilmiş, tekrar kullanılabilir yardımcı sınıflar ve paketler içeren bir utility (yardımcı) kütüphanesidir.
Bu kütüphane; matematiksel işlemler, metin işleme fonksiyonları ve genel yardımcı (utils) sınıflarını tek bir yapı altında toplar.

Proje, Nesne Yönelimli Programlama (OOP) prensiplerini
(kapsülleme, kalıtım, polimorfizm ve abstraction) açık ve anlaşılır biçimde uygulamak amacıyla geliştirilmiştir.

🎯 Projenin Amacı

Tekrar kullanılabilir bir Java kütüphanesi geliştirmek

Interface ve abstract class kullanımını göstermek

Paketleme (package) mantığını öğretmek

Projeyi .jar formatında dışa aktarılabilir hale getirmek

OOP kavramlarının gerçek bir kütüphane yapısı üzerinde uygulanmasını sağlamak

🗂️ Paket Yapısı
ParlayanYildizlar
└── src
    ├── utils
    ├── math
    └── text

🔧 Utils Paketi

Genel yardımcı işlemleri ve loglama altyapısını içerir.

utility
Genel yardımcı işlevleri tanımlayan interface

helper
Rastgele sayı üretme, saat gösterimi gibi yardımcı metotları içerir

logger
Loglama işlemleri için soyut (abstract) sınıf

consoleLogger
Log mesajlarını konsola yazdıran somut sınıf

➗ Math Paketi

Matematiksel işlemleri içeren sınıflardan oluşur.

Toplama, çıkarma, çarpma vb. işlemler

Interface + concrete class yapısı kullanılmıştır

Matematiksel işlemlerin soyutlanmasını sağlar

📝 Text Paketi

Metin işleme ve biçimlendirme işlemlerini içerir.

String işlemleri

Metin yardımcı sınıfları

Interface ve abstract class yapıları ile esnek tasarım

🧠 Kullanılan OOP Kavramları

Interface: utility, TextProcessor

Abstract Class: logger, TextFormatter

Inheritance (Kalıtım):
consoleLogger extends logger
TitleCaseFormatter extends TextFormatter

Polymorphism (Çok Biçimlilik):
log() ve formatla() metodlarının farklı implementasyonları

Encapsulation (Kapsülleme):
Sınıfların sorumluluklarına göre ayrılması

📦 Kütüphaneyi Kullanma

Kütüphaneyi başka bir projede kullanmak için:

Projeye sağ tık → Properties

Libraries → Add JAR/Folder

ParlayanYildizlar.jar dosyasını seç

▶️ Örnek Kullanım
import utils.helper;
import utils.consoleLogger;

public class Main {
    public static void main(String[] args) {

        helper h = new helper();
        h.printInfo();
        h.showCurrentTime();

        consoleLogger log = new consoleLogger();
        log.log("ParlayanYildizlar Library aktif!");
    }
}

📝 Notlar

Proje eğitim amaçlı geliştirilmiştir

Java SE ile uyumludur

Genişletilmeye açıktır

Yeni paketler ve sınıflar eklenebilir

👥 Hazırlayanlar
1247008050 - Elvan Kapağan
1247008017 - Tuğba Pınarbaşı
1247008004 - Beyza Başak (Proje Lideri)
