
package text;

/**
 *test sınıfı
 * @author elvan
 */
public class testText {
    public static void main(String[] args){
        
        // 1)TextProcessor interface - StringHelper sınıfı testi
        TextProcessor helper = new StringHelper(); //interface türünden referans alarak stringhelper nesnesi oluşturuyor
        
        String metin = "elvan bilgisayar programciligi ogrencisidir";
        
        System.out.println("Orijinal: "+metin);
        
        System.out.println("Kelime Sayisi: "+helper.kelimeSayisi(metin)); //interface üzerinden metodumuzu çağırıyoruz
        System.out.println("Ters Cevir: "+helper.tersCevir(metin));
        System.out.println("Buyuk Harf: "+helper.buyukHarf(metin));
        System.out.println("Kucuk Harf: "+helper.kucukHarf(metin));
        
        System.out.println("\n --Abstract Class Testi --");
        
        // 2) TextFormatter soyut sınıfı - TitleCaseFormatter testi
        TextFormatter formatter = new TitleCaseFormatter(); //abstract classtan referans alıyor, titlecaseformatter sınıfından nesne üretiyor
        
        String formatlanmis = formatter.formatla("java dersi ogrenmek cok guzel"); //bu nesne üzerinden formatla metodunu çağırdık ve bunu formatlanmis adlı değişkenimize atadık
        System.out.println("Title Case: "+formatlanmis); //değişkenimizin yazdırılması
        
    }
}
