import java.util.Arrays;
public class Task3_3 {
    static void main() {
        int[] a = {2, 3, 4, 5};
        int[][] a2 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[] b = ex3(a);
        System.out.println("Задание 3 " + Arrays.toString(b));
        int[] b2 = ex4(a2);
        System.out.println("Задание 4 " + Arrays.toString(b2));
    }

    static int[] ex3 (int[] a){

        int n = a.length;
        int[] h = new int[n];
        h[0] = a[0];
        for (int i = 1; i<n; i++){
            h[i] = h[i-1]  + a[i];

        }
        return h;


    }
    static int[] ex4(int[][] a) {
        int n = a.length;
        int m = a[0].length;
        int[] h = new int[n * m];
        int k = 0;

        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = m - 1;

        while (k < n * m) {

            for (int j = left; j <= right && k < n * m; j++)
                h[k++] = a[top][j];
            top++;

            for (int i = top; i <= bottom && k < n * m; i++)
                h[k++] = a[i][right];
            right--;

            for (int j = right; j >= left && k < n * m; j--)
                h[k++] = a[bottom][j];
            bottom--;

            for (int i = bottom; i >= top && k < n * m; i--)
                h[k++] = a[i][left];
            left++;
        }

        return h;
    }



}
