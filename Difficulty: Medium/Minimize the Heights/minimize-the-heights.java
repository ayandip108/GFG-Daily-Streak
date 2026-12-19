class Solution {
    public int getMinDiff(int[] arr, int k) {
        // code here

        int min,max;


        int n = arr.length;

        mergeSort(arr, 0, n - 1);
        int diff = arr[n - 1] - arr[0];
        for(int i =0;i<arr.length -1;i++){

            if(arr[i + 1]-k <0){
                continue;
            }
            if(arr[0]+k > arr[i+1] -k ){
                min = arr[i+1] - k;
            } else{
                min = arr[0] +k;
            }

            if(arr[i]+k > arr[arr.length - 1] -k){
                max = arr[i] +k;
            } else{
                max = arr[arr.length -1]-k;
            }

           int a = max -min;
            if(a<diff){
                diff=a;
            }

        }

        return diff;

    }

    // Merge Sort
        static void mergeSort(int[] arr, int left, int right) {

            if (left >= right) {
                return;
            }

            int mid = left + (right - left) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }

        static void merge(int[] arr, int left, int mid, int right) {

            int[] temp = new int[right - left + 1];

            int i = left;
            int j = mid + 1;
            int p = 0;

            while (i <= mid && j <= right) {

                if (arr[i] <= arr[j]) {
                    temp[p++] = arr[i++];
                } else {
                    temp[p++] = arr[j++];
                }
            }

            while (i <= mid) {
                temp[p++] = arr[i++];
            }

            while (j <= right) {
                temp[p++] = arr[j++];
            }

            for (int x = 0; x < temp.length; x++) {
                arr[left + x] = temp[x];
            }
        }

}