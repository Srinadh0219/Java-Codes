// left rotate element by 1 place😊️
// Time complexity is O(n) where n is n rotations
// we are using no extra space so O(1)
public class moveElement {
   public static void main(String a[]) {
      int c[] = { 2, 3, 4, 5 };
      int temp = c[0];
      for (int i = 1; i < 4; i++) {
         c[i - 1] = c[i];
      }
      c[4 - 1] = temp;
      for (int i = 0; i < 4; i++) {
         System.out.print(c[i] + " ");
      }
   }
}
