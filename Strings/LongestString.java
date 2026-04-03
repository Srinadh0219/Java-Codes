import java.util.*;
public class LongestString {
  public static void main(String args[]){
    String Veg[]={"tomato","Potato","Sun flower"};
    String largest=Veg[0];

    for(int i=1;i<Veg.length;i++){
      if(Veg[i].length()>largest.length()){
        largest=Veg[i];
      }
    }
    System.out.println(largest);
  

   
    
  }
}
