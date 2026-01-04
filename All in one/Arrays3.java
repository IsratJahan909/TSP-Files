import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Arrays;

public class Arrays3 {
    /**
     * @param args
     */
    public static void main(String[] args) {
        // Coverting arrays to list

        // List<String>

        List<Integer> intList = new ArrayList<>();
        intList.add(50);
        intList.add(100);
        intList.add(120);
        System.out.println("Array as list " + intList);

        List<Integer> intList = new ArrayList<>();
        intList = Arrays.asList(intArr);
        Integer[] intArr = new Integer[4];
        intArr[0] = 50;
        intArr[1] = 100;
        intArr[2] = 120;
        intArr[3] = 150;
        System.out.println("Array  " + Arrays.toString(intArr));



        
        // For loop
        // int sum = 0;
        // for (int i = 0; i < intArr.length; i++){
        // if (intArr[i]!= null){
        // sum += intArr[i];
        // }
        // }
        // System.out.println("sum of array:" + sum);



        // For Each loop
        Integer sum = 0;
        for (Integer value : intArr) {
            if (value != null) {

                sum += value;
            }
        }

        System.out.println("Total sum : " + sum);

        // ??Convert array to stream and peforn operators
        // sum = Arrays.stream (intArr).sum; //sum od elements in arrays
        // System.out.println("Total sum : " + sum);
        

        Integer sum = 0;
        sum = Arrays.stream(intArr).filter(Objects::nonNull).mapToInt(Integer::intValue).sum();
    }
}
