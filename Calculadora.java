
    public class Calculadora {
    
    public static double somar(double numero1, double numero2){
        return numero1 + numero2;
    }

    public static double subtrair(double numero1, double numero2){
        return numero1 - numero2;
    }

    public static double multiplicar(double numero1, double numero2){
        return numero1 * numero2;
    }

    public static double dividir(double numero1, double numero2){
        return numero1 / numero2;
    }

     public static void main(String[] args){
        double numero1 = 10;
        double numero2 = 20;
        double somar = somar(numero1, numero2);
        double subtrair = subtrair(numero1, numero2);
        double multiplicar = multiplicar(numero1, numero2);
        double dividir = dividir(numero1, numero2);

        System.out.println("O resultado da soma é: " + somar);
        System.out.println("O resultado da subtração é: " + subtrair);
        System.out.println("O resultado da multiplicação é: " + multiplicar);
        System.out.println("O resultado da divisão é: " + dividir);
    }
}

        
       
    

