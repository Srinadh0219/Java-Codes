

public class Fibanocci {
  public static int Fib(int n){
    if(n==0 || n==1){
      return n;
    }
    int f1=Fib(n-1);
    int f2=Fib(n-2);
    return f1+ f2;
  }
  public static void main(String a[]){
    int n=5;
    System.out.println(Fib(24));
    System.out.println(Fib(25));
    System.out.println(Fib(26));
    System.out.println(Fib(27));
    System.out.println(Fib(28));
  }
}
