// Miguel José 
// 1261944632

public class App {

    public static int somaarray(int[] array){
        int soma = 0 ;
        for(int i : array){
            soma += i;
        }
        return soma;
    }

    public static void main(String[] args) throws Exception {
        
        int numeros[] = {20,20,20,20};

        System.err.println(somaarray(numeros));
    }
}
