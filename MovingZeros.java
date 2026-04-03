import java.util.*;

public class MovingZeros {
  public static void main(String args[]){
    int a[]={1,0,-2,5,0,4,2,0};
   int index=0;
    for(int i=0;i<a.length;i++){
      if(a[i]!=0){
       a[index]=a[i]; // if num is nonzero then increment index
       index++;
      }
    }
    while(index < a.length){
      a[index]=0;     // now at end Zeros are added 
      index++;
    }

    int nonZero=0;
    for(int num:a){   // Counting no.of Non-Zero Numbers
      if(num!=0)
     nonZero++;
    }

  Arrays.sort(a,0,nonZero); // sorting the array upto nonZero number

    for(int b:a){
      System.out.println(b);
    }
  }
}
