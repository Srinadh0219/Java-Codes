public class Code_a {
  public static void main(String args[]){
    int p=4;
   int t=1;
  
   /// Dont see output in VS code bcz tab size is decrese

    for(int i=0;i<=5;i++)
        {
          for(int j=0;j<p;j++){
          
            System.out.print("\t");
          }
          for(int j=0;j<t;j++){
            System.out.print("*\t");
          }
          p--;
          t++;
          System.out.println();
        }
       
  }
}
