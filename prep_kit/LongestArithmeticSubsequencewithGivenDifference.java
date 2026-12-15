import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'findLongestArithmeticProgression' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER_ARRAY arr
     *  2. INTEGER k
     */

    public static int findLongestArithmeticProgression(List<Integer> arr, int k) {
        //we eliminate the duplicated numbers
        if(arr.isEmpty()||arr.size()==0)return 0;
        if(arr.size()==1) return 1;
        HashSet<Integer> numbers = new HashSet<>(arr);
        int major=1;

        for (Integer x : numbers) {
            int next = x-k;
            if(numbers.contains(next)){
                continue;//this is not the beginning of the list
            }

            int aux=x+k;
            int current=1;
            while(numbers.contains(aux)){    
                current++;
                
                aux+=k;
            }
            major=Math.max(major,current);
        }
        return major;
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        // Leemos la cantidad de elementos del arreglo
        int arrCount = Integer.parseInt(bufferedReader.readLine().trim());

        // Leemos cada uno de los elementos de la lista desde la entrada estándar
        List<Integer> arr = IntStream.range(0, arrCount).mapToObj(i -> {
            try {
                return bufferedReader.readLine().replaceAll("\\s+$", "");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        })
            .map(String::trim)
            .map(Integer::parseInt)
            .collect(toList());

        // Leemos el valor de k (la diferencia común de la progresión)
        int k = Integer.parseInt(bufferedReader.readLine().trim());

        // Llamamos a nuestro método principal
        int result = Result.findLongestArithmeticProgression(arr, k);

        // Imprimimos el resultado final en la consola
        System.out.println(result);

        bufferedReader.close();
    }
}
