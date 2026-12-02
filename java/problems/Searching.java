package problems;

public class Searching {
    public int binarySearch(int[] num, int left, int right, int target) {
        int middle = left + (right - left) / 2;
        if (target == num[middle]) {
            return middle;
        } else if (target < num[middle]) {
            binarySearch(num, left, middle, target);
        } else {
            binarySearch(num, middle + 1, right, target);
        }

        return -1;
    }
    
    /*    Please test thoroghly on this program and find the edge cases
    // this is for array sorted in ascending order what if the array os sorted in descending order?? 
    public int binarySearch2(int[] num, int left, int right, int target) {
        int mid;
        while (left < right) { // should we keep the comparison to <=??
            mid = left + (right - left) / 2;
            if (num[mid] < target) {
                start = mid + 1; // should it be start = mid?
            } else if (num[mid] > target) {
                end = mid; // should it be end = mid + 1
            } else {
                return mid;
            }
        }

        return -1;
    }

    // to check of the array is in ascending order or descccending order compare last and first.

    */

    // OrderAgnostic binart search
    public int binarySearch3(int[] num, int left, int right, int target) {

        boolean isAscending = num[left] < num[right];
        int mid;
        while (left <= right) {
            mid = left + (right - left) / 2;
            if (num[mid] == target) {
                return mid;
            }

            if (isAscending) {
                if (num[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            } else {
                if (num[mid] > target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
    
}