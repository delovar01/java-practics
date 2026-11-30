public class Task3_2 {
    static void main() {
        int[] a = {5, 3, 8, 3, 1};
        int n = a.length;
        for (int i = 0; i < n; i++){
            for (int j = i+1; j<n; j++){
                if (a[i] == a[j]){
                    System.out.print((i+1) + " " + (j+1));
                    return;
                }
            }
        }

    }
}
