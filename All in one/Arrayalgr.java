// public class Arrayalgr {
//     public static void main(String[] args) {
//         int [] arr = {5, 3, 8, 4, 2};
//         bubbleSort(arr);
//         for(int num : arr)
//         {System.out.println(num + " ");}
//     }
//     static void  bubbleSort(int[] arr){
//         for (int i = 0; i < arr.length-1; i++){
//             for(int j = 0; j < arr.length-i-1; j++){
//                 if (arr[j] > arr[j+1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                 }
//             }
//         }
//     }
// }


public class Arrayalgr {
    public static void main(String[] args) {
        int[] arr = { 5, 3, 8, 4, 2};
        System.out.println();
        bubbleSort(arr);
        System.out.println(arr);
        for (int num : arr)
        {System.out.println(num + " ");}
    }


    static void bubbleSort (int[] arr){
        for (int i = 0; i < arr.length-1; i++){
            for (int j = 0; j< arr.length-i-1; j++){
                if (arr[j] > arr [j+1]){
                   int temp = arr[j];
                   arr[j] = arr[j+1];
                   arr[j+1] = temp;
                }
            }
        }
    }
}