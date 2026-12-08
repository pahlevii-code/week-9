public class suhu {
    int celcius;
    double fahrenheit;
    double reamur;
    static double fahrenheit(int celcius){
        return (celcius*9/5)+32;
    }
    static double kelvin(int celcius){
        return celcius+273.15;
    }
    static double reamur(int celcius){
        return celcius*4/5;
    }
    public static void main(String[] args){
        System.out.println("Suhu dalam Fahrenheit: "+fahrenheit(30));
        System.out.println("Suhu dalam Kelvin: "+kelvin(30));
        System.out.println("Suhu dalam Reamur: "+reamur(30));
    }
}
