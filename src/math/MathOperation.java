

/**
 * MathOperaiton interface'i temel matematiksel işlemleri tanımlar.
 * Bu arayüz, dört temel işlemi gerçekleştirecek sınıflar tarfından uygulanır.
 * 
 * @author basak
 */
package math; //math klasörünün içinde olduğunu belirtiyoruz.


public interface MathOperation { //interface kullanıyoruz çünkü diğer sınıfların içerisinde kullanıyor olacağız.
    double topla(double a, double b);
    double cikar(double a, double b);
    double carp(double a, double b);
    double bol(double a, double b);
}
//Gövdesi bulunmayan metotlar yazdık. Diğer sınıflarda gövdelerini yazacağız.