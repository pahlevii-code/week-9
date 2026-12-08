public class persegipanjang {
    int panjang;
    int lebar;
    double luas;
    double keliling;
    static double luas(int panjang, int lebar){
        return panjang*lebar;
    }
    static double keliling(int panjang, int lebar){
        return 2*(panjang+lebar);
    }
    public static void main(String[] args){
        System.out.println("Luas Persegi Panjang: "+luas(5, 10));
        System.out.println("Keliling Persegi Panjang: "+keliling(5, 10));
    }
}
