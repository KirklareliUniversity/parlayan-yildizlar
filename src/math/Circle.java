
package math; //math paketinin içerisinde yer alıyor.

/**
 * Circle sınıfı, Shape sınıfını kalıtır.
 * Dairenin alan ve çevresini hesaplar.
 * @author basak
 * @see Shape //Bu sınıf Shape sınıfını extend ediyor.
 */
public class Circle extends Shape{  //Circle sınıfı, Shape sınıfından kalıtım alıyor.
    private double yaricap; //Circle'ın kendine özel bir özelliği tanımlanıyor.
    
    public Circle(String renk, double yaricap){ //Kullanıcıdan renk ve yarıçap istiyoruz.
        super(renk); //Üst sınıfın constructor'ını çağırıyoruz.
        this.yaricap = yaricap;
    }
    
    public double getYaricap(){
        return yaricap; //Yarıçapı dışarıdan okumaya yarar.
    }
    
    public void setYaricap(double yaricap){
        this.yaricap = yaricap; //Yarıçapı dışarıdan güncellemeye yarar.
    }
    
    @Override
    public double alan(){ //Shape sınıfındaki alan metodunu override ediyoruz.
        return Math.PI * yaricap * yaricap; //Math.PI = pi sayısı anlamına geliyor.
    }
    
    @Override
    public double cevre(){ //Shape sınıfındaki cevre metodunu override ediyoruz.
        return 2 * Math.PI * yaricap;
    }
}
