
package prob1_s7;

public class Prob1_s7 {

    public static void main(String[] args) {
     int[] num=new int[100];
     int sum=0;
      for(int p=0;p<num.length;p++){
         num[p]=(int)(Math.random()*100);
         sum +=p;
         
     }
     int avg =sum/100;
     for (int i=0;i<num.length;i++){
         System.out.println(i+"="+num[i]);
     }
     
        System.out.println("Average is: "+avg);
        int count=0;
        for(int k=0;k<num.length;k++){
            if(num[k]>avg){
           count++; 
        }
        }
        System.out.println("There is: "+count+" above average");
    }
    
}
