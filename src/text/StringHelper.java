
package text;

/**
 * StringHelper sınıfı, TextProcessor arayüzünü uygular.
 * Metinlerle ilgili temel işlemleri yapar.
 * @author elvan
 */
public class StringHelper implements TextProcessor{ 
    
    @Override
    public int kelimeSayisi(String metin){
        if(metin==null || metin.isEmpty()) return 0; //Metin boş veya yoksa kelime 0'dır.
        return metin.trim().split("\\s+").length; //trim ile baş ve sondaki boşlukları sileriz.
        //length kelime sayımızı verir.split bir veya daha fazla boşluğa göre ayır.
    }
    
    @Override
    public String tersCevir(String metin){
        return new StringBuilder(metin).reverse().toString();
        //reverse ters çevirir. 
    }
    
    @Override
    public String buyukHarf(String metin){
        return metin.toUpperCase();
        //metni tamamen büyük harf yapar.
    }
    
    @Override
    public String kucukHarf(String metin){
        return metin.toLowerCase();
        //metni tamamen küçük harf yapar.
    }
}
