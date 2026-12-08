import java.util.Scanner;

public class water {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int test_cases = sc.nextInt();
        while (test_cases-- > 0) {
            int n = sc.nextInt();
            int water = sc.nextInt();
            int arr[] = new int[n];
            for(int i = 0; i<n; i++){
                arr[i] = sc.nextInt();
            }
            int min = arr[0], max = arr[0];
            for (int i : arr) {
                max = Math.max(max, i);
                min = Math.min(min, i);
            }
            int low = min, high = max, mid = 0, vacant = 0, closest = 0;
            while ((low < high)) {
                mid = Math.floorDiv(low + high, 2);
                if (closest == mid) {
                    System.out.println(mid);
                    break;
                }

                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] < mid) {
                        vacant += (mid - arr[i]);
                    }
                }
                System.out.println(vacant);
                closest = mid;
                if (vacant > water) {
                    high = mid;
                } else if (vacant < water) {
                    low = mid;
                } else {
                    System.out.println(mid);
                    break;
                }
                vacant = 0;
            }
        }
        sc.close();
    }
}
