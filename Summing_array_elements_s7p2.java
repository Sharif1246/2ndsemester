
package summing_array_elements_s7p2;

import java.util.Scanner;

public class Summing_array_elements_s7p2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
 int[] arr= new int[5];
        for(int l=0;l<arr.length;l++){
            arr[l] = in.nextInt();
        }
        
        int sum=0;
        for(int j=0;j<arr.length;j++){
            sum +=arr[j];
        }
        
        System.out.println("sum of numbers you entered is: "+sum);
        
    }
    
}
