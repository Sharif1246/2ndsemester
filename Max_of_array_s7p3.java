
package max_of_array_s7p3;

public class Max_of_array_s7p3 {

    public static void main(String[] args) {
       double[] arr= {12,34,6,8,10};
       
       double max=arr[0];
       for(int i=1;i<arr.length;i++){
           if(arr[i]>max){
               max =arr[i];
           }
       }
        System.out.println("THE BIGGEST NUMBER IS: "+max);
    }
    
}
