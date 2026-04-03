import java.util.Arrays;
public class Anagram {
  public static boolean Check(String s1,String s2){
    char a[]=s1.toCharArray();
    char b[]=s2.toCharArray();

    Arrays.sort(a);
    Arrays.sort(b);

    return Arrays.equals(a,b);

  }
  public static void main(String a[]){
    System.out.println(Check("listen", "silent"));
  }
}
