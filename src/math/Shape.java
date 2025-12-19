
package math;

/**
 * Shape soyut (abstract) sınıfı, tüm geometrik şekilllerin ortak yapısını tanımlar.
 * 
 * @author basak
 */


public abstract class Shape { //abstract olduğu için diğer sınıflar adına şablon görevi görecek.
    private String renk; //private olduğu için sadece bu sınıf erişebilir.
    
    public Shape(String renk){ //Contructor yani yapıcı metot oluşturuyoruz.
        this.renk = renk; 
    }
    
    public String getRenk(){
        return renk; //Getter. Şeklin rengini okumasını sağlar.
    }
    
    public void setRenk(String renk){
        this.renk = renk; //Setter. Şeklin rengini değiştirmesini sağlar.
    }
    
    /* Şeklin alanını hesaplar. */
    public abstract double alan();
    
    /* Şeklin çevresini hesaplar. */
    public abstract double cevre();
}
