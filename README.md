ParlayanYildizlar Java Utility Library

->Proje Tanımı

  ParlayanYildizlar, Java dilinde geliştirilmiş, tekrar kullanılabilir yardımcı sınıflar ve paketler
içeren bir *utility* kütüphanesidir. Bu kütüphane; matematiksel işlemler, metin işlemleri
ve genel yardımcı (utils) fonksiyonları tek bir yapı altında toplar.

Proje, Nesne Yönelimli Programlama (OOP) prensiplerini (kapsülleme, kalıtım, polimorfizm
abstraction) açık şekilde uygulamak amacıyla geliştirilmiştir.

->Projenin Amacı

 .Tekrar kullanılabilir Java kütüphanesi geliştirmek

 .Interface ve abstract class kullanımını göstermek

 .Paketleme mantığını öğretmek

 .Projeyi .jar formatında dışa aktarılabilir hale getirmek

->Paket Yapısı

  ParlayanYildizlar
  └── src
       ├── utils
       ├── math
       └── text

Utils Paketi

Genel yarıdmcı ve loglama işlemlerini içerir.

.utility -> Genel yardımcı işlevler için interface
.helper -> Rastgele sayı, saat gösterimi gibi yardımcı metotlar
.logger -> Loglama için abstract sınıf
.consoleLogger -> Konsola log yazdıran sınıf

Math Paketi

Matematiksel işlemleri içerir.

.Toplama, çıkarma, çarpma vb. işlemler
.Interface + concrete class yapısı

Text Paketi

Metin işleme fonksiyonlarını içerir.

.String işlemleri
.Metin yardımcı sınıfları

-> Kullanılan OOP Kavramları

.Interface: utility
.Abstract Class: logger
.Inheritence: consoleLogger extends logger
.Polymorphism: log() metodunun farklı implementasyonları
.Encapsulation: Sınıf içi metotların sorumluluklara göre ayrılması

-> Kütüphaneyi Kullanma
 
Başka bir projede kullanmak için:

1. Projeye sağ tık > Properties
2. Libraries > Add Jar/Folder
3. ParlayanYildizlar.jar seçilir

Örnek Kullanım:

import utils.helper;
import utils.consoleLogger;


public class Main {
public static void main(String[] args) {
helper h = new helper();
h.printInfo();


consoleLogger log = new consoleLogger();
log.log("Library aktif!");
}
}

Notlar:

.Proje eğitim amaçlıdır.
.Java SE ile uyumludur.
.Genişletmeye açıktır.

