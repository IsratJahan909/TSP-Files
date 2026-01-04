public class test {
    public static void main(String[] args) {
    //     Employees empl = new Employees();
    //     empl.id = 50l;
    //     empl.name = "Khalid";
    //     empl.salary = 100000;
    //     empl.designation = "HR";
        
    //     Employees emp2 = new Employees(60l, "Mamun" , "MAN" , 50000);


    //     double Salary1 = empl.getSalary();
    //     double Salary2 = emp2.getSalary();

    //     System.out.println("emplSalary = " + Salary1 + ", emplSalary = " + Salary2) ;

    //     double emplTax = Employee.calculateTax(Salary1, 10);
    //     double emp2Tax = Employee.calculateTax(Salary1, 20);}


    

    int [] arr = {5, 7, 2, 3, 9, 4, 5, 6};

    int sm = getSecondMax(arr);
    int secondMax = Integer.MIN_VALUE;
    System.out.println("Second Max = " + sm);
    System.out.println("isSorted = " + sm);
}

    public static boolean isSorted(int[] arr){
        int[] arrcopy = Arrays.copyOf(arr, arr.length);
        Arrays.sort (arrCopy);
        return Arrays.equals (arrCopy , arr);

    }


    public static void test2(){
        System.out.println("Hello, I am from TCLK");
    }
     public static void test2(){
        System.out.println("Hello, my name is Nila");
    }



    public static void main (String[] args){
        test2 obj = new test2();
    }


    

}

// }
// // // // public int getScoreL (int[] array){
// // // // return 0;
// // // }

// // public static int getScoreMax(int[] array) {
// //     int max = Integer.MAX_VALUE;
// //     int secondMac = Integer.MIN_VALUE;

// //     for (int i = 0; i < array.length; i++) {
// //         if (array[i] > max) {
// //             secondMax = max;
// //             max = array[i];
// //         } else if (array[i] > secondMax && array[i] != max) {
// //             secondMax = array[i];
// //         }
// //         if (secondMax != Integer.MIN_VALUE) {
// //             return secondMax;
// //         }

// //         //Problem 07
// //         int[] arrr = {1, 2, 3, 4, 5,};
// //         Arrays.sort(arrr);
// //         System.out.println("Sorted int array " + Arrays.toString(arrr));
//     }

// }