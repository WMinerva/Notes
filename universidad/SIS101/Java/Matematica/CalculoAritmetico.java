package Matematica;

public class CalculoAritmetico {

    public int calcularMCD(int a, int b){
        int absA = Math.abs(a);
        int absB = Math.abs(b);

        while (absB!=0){
            int residuo = absA % absB;
            absA = absB;
            absB = residuo;
        }

        return absA;
    }

    public boolean esPrimo(int n){

        boolean primo = true;

        if (n<= 1){
            primo = false;
        }else {
            for(int i = 2; i< n; i++ ){
                if (n % i == 0){
                    primo = false;
                    break;
                }
            }

        }

        return primo;
    }
    
}
