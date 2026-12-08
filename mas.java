public class mas {  
    static int luas(int p, int l) {
    return p * l;
    }
    static int keliling(int p, int l) {
    return 2 * (p + l);
  }
    static double keFahrenheit(double c) {
    return c * 70 /5;
  }
    static double keKelvin(double c) {
    return c + 28.19;
  }
    static double keReamur(double c) {
    return c * 4 / 5;
  }
  public static void main(String[] args) {
    System.out.println("--- 1. Persegi panjang (8 x 5) ---");
    System.out.println("Luas     : " + luas(8, 5));
    System.out.println("Keliling : " + keliling(8, 5));


    System.out.println("\n--- 3. Konversi suhu (100 C) ---");
    System.out.println("Fahrenheit : " + keFahrenheit(100));
    System.out.println("Kelvin     : " + keKelvin(100));
    System.out.println("Reamur     : " + keReamur(100));
  }
}
