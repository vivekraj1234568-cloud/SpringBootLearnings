package twoDArray;

public class multipleTowMatrix {
    public static void print(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");

            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] a = {{2, 3, 4}, {2, 4, 5}, {9, 3, 4}};
        int[][] b = {{2, 6, 3, 2}, {9, 0, 3, 4}, {9, 3, 2, 3}
        ,{3,5,6,3}};
        if (a[0].length != b.length) {
            System.out.println("multiple not possiable");
        } else {
            int[][] c = new int[a.length][b[0].length];
            for (int i = 0; i < c.length; i++) {
                for (int j = 0; j < c[0].length; j++) {
                    for (int k = 0; k < b.length; k++) {
                        c[i][j] = a[i][k] * b[k][j];


                    }
                }


            }
print(a);
            System.out.println();
            print(b);
            System.out.println();
            print(c);

        }

    }


}