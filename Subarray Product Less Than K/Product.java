public class Product {
    public static void main(String[] args) {
        int arr[] = {10,5,2,6};
        int k = 100, count = 0;
        for(int i : arr){
            if(i < k){
                count++;
            }
        }

        // System.out.println(count);
        if(count == 0){
            System.out.println(0);
        } else {
            int i = 0, product = arr[i];
            for(int j = 1; j <arr.length; j++){
                if(product * arr[j] < k){
                    product *= arr[j];
                    System.out.println("i: " + i + " j: " + j + " product: " + product);
                    count++;
                    if(((i < arr.length - 1) && (j == arr.length - 1))){
                        i++;
                        j = i;
                        product = arr[i];
                    }
                } else if ((product * arr[j] >= k) || ((i < arr.length - 1) && (j == arr.length - 1))){
                    i++;
                    j = i;
                    product = arr[i];
                }
            }
            System.out.println(count);
        }
    }

}
