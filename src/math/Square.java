
package math; //math paketinin içinde olduğunu belirtiyoruz.

/**
 * Square sınıfı, Shape sınıfını kalıtır.
 * Karenin alan ve çevresini hesaplar.
 * @author basak //bu sınıfı yazanın adı
 * @see Shape //Bu sınıf Shape sınıfını extend ediyor, dolayısıyla ilişkisi var.
 * @see Circle //Aynı pakette başka bir şekil sınıf var.(Referans gösteriyoruz.)
 */
public class Square extends Shape{ //Shape sınıfını miras alıyor.
    private double kenar; //Bu sınıfa özel bir özellik tanımlıyoruz.
    
    public Square(String renk, double kenar){ //Kullanıcıdan renk ve kenar istiyoruz.
        super(renk); //Üst sınıfın constructor'ını çağırıyoruz.
        this.kenar = kenar;
    }
    
    public double getKenar(){
        return kenar; //Kenarı dışarıdan okumaya yarar.
    }
    
    public void setKenar(double kenar){
        this.kenar = kenar; //Kenarı dışarıdan güncellemeye yarar.
    }
    
    @Override
    public double alan(){ //Shape sınıfındaki alan metodunu override ediyoruz.
        return kenar * kenar;
    }
    
    @Override
    public double cevre(){ //Shape sınıfındaki cevre metodunu override ediyoruz.
        return 4 * kenar;
    }
}
