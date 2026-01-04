import java.util.Comparator;

public class Arrays2 {
    public static void main(String[] args, int[] myArr) {

        // ------2. Multi-Dimensional Array--------
        System.out.println("-----------Multi-Dimensional Array------------");
        int[][] matrix = {
                { 1, 2, 3, 4, 2, 4, 5 },
                { 4, 5, 6, 7, 9, 10 },
                { 7, 8, 10, 11, 12, 13, 78, 90, 100 }

        };

        // for (int[] arr : matrix) {
        //     for (int num : arr) {
        //         System.out.println(num + " ");
        //     }
        // }

        for (int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix [i].length; j++){
                System.out.println(matrix [i][j] + " ");
            }
            System.out.println();
        }
        // Enhanced for loop
        for(int[] arr : matrix){
            for (int num : arr) {
                System.out.println(num + " ");
            }
            System.out.println();
        }

        // 3.Jaggad (Ragged) Array
        System.out.println("----3.Jaggad (Ragged) Array----");
        int[][] jagged = new int [3][];

        jagged [0] = new int[] {1, 2};
        jagged [1] = new int[] {3, 4, 5};
        jagged [2] = new int[] {6};

        System.out.println("Jagged Array:");
        for (int [] row : jagged) {
            for (int val : row) {
                System.out.println(val + " ");
            }
            System.out.println();
        }

    //4. Using java.util.Arrays 
    System.out.println("---------4.Using java.util.Arrays---------------");  
    int[] scores = { 88, 55, 77, 99, 66} ;
    String [] names = {"Alice" , "Bob" , "Charlie","David", "Eve"};
    String x = Arrays.toString(names);

    String [][] array2D = {{"a", "b", "c"}, {"d", "e", "f"}, {"g", "h", "i"}};
    System.out.println("2D Array:"+ Arrays.deeptoString(array2D));
    
    System.out.println("Arrays" );


    // Converting arrays to strings
    System.out.println("Scores:" + Arrays.toString(names) );
    //Sorting 
    Arrays.sort(names);
    System.out.println("scores ASC:"+ Arrays.toString(names) );


    Arrays.sort (names, Comparator.reverseOrder());
    System.out.println("Sorted scores DSC:" + Arrays.toStrings(names));


    //Example two dimensions:
    for (int[] is : matrix){
        Arrays.sort(is);
    }

    System.out.println("Multi-Dimensional Array;" + Arrays.deepToString(matrix));


    int[] myAr = {10, 8, 6, 4, 3, 8, 7};
    Arrays.sory(myArr);
    //3, 4, 6, 7, 8, 8, 10
    //10, 4, 6, 7, 8, 8, 3
    //10, 8, 6, 7, 8, 4, 3
    //10, 8, 8, 7, 6, 4, 3

    for (int i = 0; i < myArr.length / 2; i++) {
        int temp = myArr [i];
        myArr[i] = myArr[myArr.length - 1 - i];
        myArr [myArr.length - 1 - i] = temp;

        System.out.println(Arrays.toStrin(myArr));
    }


    // int [] newArr = new int [myArr.length];

    // for (inst i = 0; i < myArr.length; i++){
    //     newArr[i] = myArr[]
    // }

    // Searching
    System.out.println("-------------Searching----------------------");
    int[] myScores = {88, 55, 77, 99, 66, 67, 89, 56, 57};
    for (int i = 0; i <myScores.length; i++) {
        if ( 66 == myScores[i]){
            System.out.println("Index of 66 " + i);

            int index = Arrays.binarySearch(myScores, 99);
            System.out.println("Index of 99:" + index);
        }
    }

    // System.out.println(myScores.indexOf());


    //coping part of an array
    int[] top3 = Arrays.copyOf(myScores, 3);
    System.out.println("Top 3 scores:" + Arrays.toString(top3));


    // int[][] matrix = {
    //             { 1, 2, 3, 4, 2, 4, 5 },
    //             { 4, 5, 6, 7, 9, 10 },
    //             { 7, 8, 10, 11, 12, 13, 78, 90, 100 }

    };

    // for (int i = 0; i < matrix.length; i++){
    //     for (int j = 0; j < matrix[i].length; j++) {
    //         if(99 == matrix [i][j] + " ");
             


        //    //Equals
        //     int [] copy ={55, 66, 77, 88, 89};
        //     boolean areEqual = Arrays.equals(scores, copy);
        //     System.out.println("Are scores and copy equal? " + areEqual);

            // 
            
       
  

    
    }
}
