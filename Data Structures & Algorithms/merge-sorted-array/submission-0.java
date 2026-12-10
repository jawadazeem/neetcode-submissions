class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int ptr = m - 1;
        int ptr2 = n - 1;

        for (int i = m + n - 1; i >= 0; i--) {
            if (ptr2 < 0) {
                break;
            }
            if (ptr >= 0 && nums1[ptr] >= nums2[ptr2]) {
                nums1[i] = nums1[ptr];
                ptr--;
            } else {
                nums1[i] = nums2[ptr2];
                ptr2--;
            }
        }
    }
}