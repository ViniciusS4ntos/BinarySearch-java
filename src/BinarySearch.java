import java.util.List;

public class BinarySearch {

    public static void main(String[] args) {
//                                    0,1,2,3,4,5
        List<Integer> lista = List.of(5,3,6,7,9,11);

        // ordenando lista
        List<Integer> numeros = lista.stream().sorted().toList();

        // bug com o 5
        int target = 11;

        binarySearch1(numeros, target);

    }

    public static void binarySearch1(List<Integer> numeros, int target){



        // comeco
        int r = 0;

        // fim
        int l  = numeros.size() - 1;

        while (r <= l){

            int m = (r+l) / 2;

            if (target == numeros.get(m)){
                System.out.println("Indice: " + m + "\nValor: " + numeros .get(m));
                return;
            }

            if (target > numeros.get(m)){
                r = m + 1;
            } else if (target < numeros.get(m)){
                l = m - 1;
            }
        }

    }



}
