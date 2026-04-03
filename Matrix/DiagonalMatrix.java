public class DiagonalMatrix {

  public static int diagonalSum(int mat[][]) {
    int sum = 0;

    // 4*4 matrix and above size

    // for (int i = 0; i <mat.length; i++) {
    // for (int j = 0; j <mat[0].length; j++) {
    // if (i == j) {
    // sum += mat[i][j];
    // } else if (i + j == mat.length - 1) {
    // sum += mat[i][j];
    // }
    // }
    // }
    // return sum;
    // }

    
    // mat.length=no.of rows
    // mat[0].length=no.of cols

    // for 3*3 matrix we see one common number will add in both primary diagonal and
    // Secondary diagonal

    for (int i = 0; i < mat.length; i++) {
      // PD
      sum += mat[i][i];

      // SD
      if (i != mat.length - 1 - i) {
        sum += mat[i][mat.length - 1 - i];
      }
    }

    return sum;
  }

  public static void main(String args[]) {
    int mat[][] = { { 1, 2, 3, 4 },
        { 5, 6, 7, 8 },
        { 9, 10, 11, 12 },
        { 13, 14, 15, 16 } };
    System.out.println(diagonalSum(mat));
  }

}
