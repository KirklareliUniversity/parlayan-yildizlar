
package text; //bu sınıf text paketinin içinde

/**
 * TextFormatter soyut sınıfı, metin biçimlendirme için temel yapı sağlar. 
 * Alt sınıflara boş şablon sunar
 * @author elvan
 */
public abstract class TextFormatter {
    public abstract String formatla(String metin); //gövdesiz metotumuz. alt sınıflar bunu override etmek zorunda
}
