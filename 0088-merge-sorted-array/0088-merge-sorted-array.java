
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int[] k = new int[m + n];
        int i = 0, j = 0, x = 0;

        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                k[x++] = nums1[i++];
            } 
            else {
                k[x++] = nums2[j++];
            }
        }

        while (i < m) {
            k[x++] = nums1[i++];
        }
        while (j < n) {
            k[x++] = nums2[j++];
        }
        for (int a = 0; a < m + n; a++) {
            nums1[a] = k[a];
        }
    }
}
