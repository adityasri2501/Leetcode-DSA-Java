class Solution {

    public void rev(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        // for(int i = 0; i< arr.length; i++){
        //     System.out.println("arr[" + i + "] = " + arr[i]);
        // }

    }

    public void nextPermutation(int[] arr) {

        int pivot = -1;

        for (int i = arr.length - 1; i >= 1; i--) {
            if (arr[i - 1] < arr[i]) {
                pivot = i - 1;
                break;
            }
        }

        // System.out.println("Pivot = " + pivot);

        if (pivot == -1) {
            // System.out.println("Inside if");
            rev(arr, 0, arr.length - 1);
        } else {
            for (int i = arr.length - 1; i > pivot; i--) {
                if (arr[i] > arr[pivot]) {
                    int temp = arr[pivot];
                    arr[pivot] = arr[i];
                    arr[i] = temp;
                    break;
                }
            }

            rev(arr, pivot + 1, arr.length - 1);
        }

    }
}