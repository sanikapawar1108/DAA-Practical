public class BinarySearchRecursive {

    // Recursive binary search method
    static int binarySearch(int[] arr, int left, int right, int x) {
        if (left > right) {
            return -1; // Element not found
        }

        int mid = left + (right - left) / 2;

        // If the element is present at the middle
        if (arr[mid] == x) {
            return mid;
        }

        // If the element is smaller than mid, search the left half
        if (arr[mid] > x) {
            return binarySearch(arr, left, mid - 1, x);
        }

        // Otherwise, search the right half
        return binarySearch(arr, mid + 1, right, x);
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10, 12, 14};
        int x = 10;

        int result = binarySearch(arr, 0, arr.length - 1, x);

        if (result == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }
}
