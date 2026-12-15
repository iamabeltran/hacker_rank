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
     * Complete the 'isAlphabeticPalindrome' function below.
     *
     * The function is expected to return a BOOLEAN.
     * The function accepts STRING code as parameter.
     */

    public static boolean isAlphabeticPalindrome(String code) {
        if(code.isEmpty()||code.length()<=1)return true;
        int left=0;
        int right = code.length()-1;
        while(left<=right){
            char cleft=code.charAt(left);
            char cright=code.charAt(right);
            if(!Character.isLetter(cleft)){
                left++;
            }else if(!Character.isLetter(cright)){
                right--;
            }else{
                if(Character.toUpperCase(cleft)!=Character.toLowerCase(cright)){
                    return false;
                }
                right++;
                left--;
            }
        }
        return true;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String code = bufferedReader.readLine();

        boolean result = Result.isAlphabeticPalindrome(code);

        System.out.println(result ? 1 : 0);

        bufferedReader.close();
    }
}
