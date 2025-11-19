import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }
            Arrays.sort(arr);
            boolean hasDuplicate = false;

            for (int i = 1; i < n; i++) {
                if (arr[i] == arr[i - 1]) {
                    hasDuplicate = true;
                    break;
                }
            }
            System.out.println(hasDuplicate ? "NO" : "YES");
        }

        scanner.close();
    }
}