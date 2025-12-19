
/**
 * Calculator sınıfı, MathOperation arayüzünü uygular.
 * Dört temel matematiksel işlemi gerçekleştirir.
 * @author basak
 */
package math; //matematik isimli paketin içerisinde


public class Calculator implements MathOperation{ //MathOperation'daki tüm metotları override ediyoruz.
    
    @Override
    public double topla(double a,double b){ //iki tane double sayı alıyor.
        return a+b; //toplama işlemi yaparak sonucu geri gönderiyor.
    }
    
    @Override
    public double cikar(double a, double b){
        return a-b;
    }
    
    @Override
    public double carp(double a, double b){
        return a*b;
    }
    
    @Override
    public double bol(double a, double b){
        if(b==0) throw new ArithmeticException("Sifira bolme hatasi!");
        return a/b;
    }
    /*throw new ArithmeticException hatayı fırlatmamıza yarıyor, farklı bir kod da yazabilirdik
    fakat en mantıklısı budur. Örneğin if (b == 0) return 0; diyebilirdik fakat o zaman 8/0=0 oluyor
    ve bu doğru değil.
    */
}
