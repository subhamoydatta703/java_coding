

public class binary_search {
    public static int binarySearch(int arr[], int key) {
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] > key) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;

    }

    public static void main(String[] args) {
        int arr1[] = { 1, 2, 3, 4, 5, 6 };
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the element you want to find: ");
        // int key = sc.nextInt();

        int s = binarySearch(arr1, 5);
        System.out.print(s);
    }
}
