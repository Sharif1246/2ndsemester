
package random_shuffling_s7p4;

public class Random_shuffling_s7p4 {

    public static void main(String[] args) {
       int[] arr= {5,22,34,56,98};
       
       for(int i=4;i>0;i--){
          int j=(int)(Math.random()*(i+1));
          
          double temp=arr[i];
          arr[i] =arr[j];
          arr[j] =(int) temp;
          
       }
       
       double temp=arr[0];
       for(int i=1;i<arr.length;i++){
           arr[i-1]=arr[i];
       }
       
       
        arr[arr.length-1]=(int) temp;
        
        for(int i=0;i<arr.length;i++ ){
            System.out.print(arr[i]+"\t");
        }
        
        
       
    }
    
}
