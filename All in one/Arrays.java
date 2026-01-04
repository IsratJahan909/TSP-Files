import java.util.Comparator;

public class Arrays {
  public static void main(String[] args) {
    //-------------1. One-Dimensional Array ------------

    System.out.println("----------1. One-Dimensional Array-------------");
    int[] numbers =  {10, 20, 30, 40, 50};


    String [] abc = new String [10];
    abc[1] = "20";
    abc[2] = "30";
    abc[3] = "40";
    abc[4] = "50";
    abc[1] = "20";
    abc[1] = "20";
    abc[7] = "80";
    abc[8] = "90";


    

    //Accessing elements
    System.out.println("First element:" + numbers[0]);
    System.out.println("Array length:" + numbers.length);

    //Modiflying an element
    numbers[4] = 100;
    System.out.println("Modified third element:" + numbers[2]);

    //Iterating using for loop
    System.out.println("All elements (for loop):");
    for (int i = 0; i < numbers.length; i++) {
        System.out.println(numbers [i] + " ");

    

    }

  }

  public static void sort(int[] is) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'sort'");
  }

  public static String toString(int[] top3) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'toString'");
  }

  public static void sort(String[] names, Comparator<?> reverseOrder) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'sort'");
  }

  public static String toStrings(String[] names) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'toStrings'");
  }

  public static String deepToString(int[][] matrix) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'deepToString'");
  }

  public static void sort(String[] names) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'sort'");
  }

  public static String deeptoString(String[][] array2d) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'deeptoString'");
  }

  public static char[] toStrin(int[] myArr) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'toStrin'");
  }

  public static void sory(int[] myArr) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'sory'");
  }

  public static int binarySearch(int[] myScores, int i) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'binarySearch'");
  }

  public static int[] copyOf(int[] myScores, int i) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'copyOf'");
  }
}

