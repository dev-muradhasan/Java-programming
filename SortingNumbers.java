public class SortingNumbers {
    public static void main(String[] args){
        int[] arr = {1,4,5,7,6,5,6,7,4,9};
        for(int i = 0; i < 10; i++){
            for (int j = i + 1; j < 10; j++){
                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Numbers in ascending order: ");
        for (int i = 0; i < 10; i++){
            System.out.println(arr[i] + " ");
        }
    }
}
