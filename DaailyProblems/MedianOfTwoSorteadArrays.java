class Solution {
    public int[] merge(int nums1[], int nums2[]) {
        int m = nums1.length, n = nums2.length;
        int nums[] = new int[m + n];
        int i = 0, j = 0, k = 0;

        while (i < m && j < n) {
            if (nums1[i] >= nums2[j]) {
                nums[k++] = nums2[j++];
            } else {
                nums[k++] = nums1[i++];
            }
        }

        while (i < m) {
            nums[k++] = nums1[i++];
        }

        while (j < n) {
            nums[k++] = nums2[j++]; // Fixed typo here
        }
        return nums;
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int arr[] = merge(nums1, nums2);
        int n = arr.length;

        if (n % 2 == 0) {
            // Use n/2 and n/2 - 1 for 0-indexed arrays
            // Cast to double to ensure floating-point result
            return (double) (arr[n / 2 - 1] + arr[n / 2]) / 2;
        } else {
            // For odd length, the middle index is exactly n/2
            return arr[n / 2];
        }
    }
}