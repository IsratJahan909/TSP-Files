public class Problems2 {
    public static void main(String[] args) {
      //Find the sum of All Elements
      
      int [] arr = {1, 2, 3, 4, 5};
      int sum = 0;
      for (int num : arr){
        sum += num;
      }
      System.out.println("Sum:" + sum);

      //Find the largest element


      int [] arr ={10, 20, 30, 5, 15};
      int max = arr[0];
      for (int i = 1; i < arr.length; i++) {
        if (arr[i] > max){
            max = arr[i];
        }
      }

      //Find the smallest element

      int [] arr = {8, 6, 2, 9, 3};
      int min = arr[0];
      for (int num : arr) {
        if ( num < min) {
          min = num;
        }
      }
      //problem 8
      static int[] removeDuplicates(int[] arr){
        return Arrays.stream(arr.distinct(). toArray();
        )
      } 
    }
}
