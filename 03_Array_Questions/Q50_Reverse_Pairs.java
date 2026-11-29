public class Q50_Reverse_Pairs {

    public static void main(String[] args) {

        int[] nums = {1, 3, 2, 3, 1};

        int ans = reversePairs(nums);

        System.out.println("Number of Reverse Pairs: " + ans);
    }

    public static int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }

    public static int mergeSort(int[] nums, int low, int high) {

        int count = 0;

        if (low >= high) {
            return count;
        }

        int mid = (low + high) / 2;

        count = count + mergeSort(nums, low, mid);
        count = count + mergeSort(nums, mid + 1, high);

        count = count + countPairs(nums, low, mid, high);

        merge(nums, low, mid, high);

        return count;
    }

    public static int countPairs(int[] nums, int low, int mid, int high) {

        int right = mid + 1;
        int count = 0;

        for (int i = low; i <= mid; i++) {

            while (right <= high && nums[i] > 2L * nums[right]) {
                right++;
            }

            count = count + (right - (mid + 1));
        }

        return count;
    }

    public static void merge(int[] nums, int low, int mid, int high) {

        int left = low;
        int right = mid + 1;

        int[] temp = new int[high - low + 1];

        int index = 0;

        while (left <= mid && right <= high) {

            if (nums[left] <= nums[right]) {
                temp[index++] = nums[left++];
            } else {
                temp[index++] = nums[right++];
            }
        }

        while (left <= mid) {
            temp[index++] = nums[left++];
        }

        while (right <= high) {
            temp[index++] = nums[right++];
        }

        for (int i = low; i <= high; i++) {
            nums[i] = temp[i - low];
        }
    }
}
