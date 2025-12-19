
package text;

/**
 *TextProcessor arayüzü, metin işleme metodlarını tanımlar.
 * @author elvan
 */
public interface TextProcessor {
    int kelimeSayisi(String metin); //Bir metindeki kelime sayısını döndürecek.
    String tersCevir(String metin); //Verilen metni tersine çevirecek.
    String buyukHarf(String metin); //Metni büüyk harfle dönüştürecek.
    String kucukHarf(String metin); //Metni küçük harfe dönüştürecek
}
