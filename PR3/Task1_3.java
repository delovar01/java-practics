public class Task1_3 {
    static void main() {
        int[] a = {10, 20, 30, 40, 50, 60};
        int n = a.length;
        System.out.print("Нечетные: ");
        for (int i = 0; i < n; i += 2) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.print("Четные: ");
        for (int i = n - 1 - n % 2; i >= 1; i -= 2) {
            System.out.print(a[i] + " ");
        }
        System.out.println();

    }

}
