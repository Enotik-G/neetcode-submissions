class Solution {
    public int[] replaceElements(int[] arr) {
        int size = arr.length;
        int[] res = new int[size];
        for(int i = 0; i < size; i++) {
            int[] arrs = Arrays.copyOfRange(arr, i+1, size+1);
            res[i] = maxArr(arrs);
        }
        res[size-1] = -1;
        return res;
    }

    static int maxArr(int[] arr) {
        int max = arr[0];
        for(int i = 1; i < arr.length; i++) {
            if(max < arr[i]) {
                max = arr[i];
            }
        }
        return max;
    }
}