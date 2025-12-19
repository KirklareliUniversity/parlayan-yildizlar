package text;

/**
 * TitleCaseFormatter sınıfı, TextFormatter sınıfından miras alıyor
 * Metni başlık biçimine dönüştürür.
 * @author elvan
 */
public class TitleCaseFormatter extends TextFormatter{
    
    @Override
    public String formatla(String metin){
        if(metin==null || metin.isEmpty()) return metin; //Metin boş ise işlem yapmadan geri döndürür.
        String[] kelimeler = metin.split(" "); //Metni boşluklara göre kelimelere ayırır. mesela ["nesne", "tabanlı", "programlama"] şeklinde böler.
        StringBuilder sb = new StringBuilder(); //Parça parça string oluşturmak için kullanılanılır. burada stringbuilder javada yazıyı ekleyerek büyütmek için kullanılan bir sınıftır. 
        //sb ise sadece değişken adıdır
        //kısaca bu boş bir yazı kutusu oluşturuyor. içine sonra kelime ekleme yapacağız şeklinde.
        
        for (String kelime:kelimeler){ //kelimeler üzerinde sırayla geziniyor
            if(kelime.length()>0){ 
                //kelime boş değilse işlem yap
                sb.append(Character.toUpperCase(kelime.charAt(0)))//kelimenin ilk harfini büyük yapar
                        .append(kelime.substring(1).toLowerCase())//Geri kalan bütün harfleri küçük yapar
                        .append(" ");//Kelimeden sonra bir boşluk ekler
            }
        }
        
        return sb.toString().trim(); 
        //Sonuçları stringe çevir,sondaki boşluğu siler ve geri döndürür
    }
}
