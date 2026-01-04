public class StringExample {
    public static void main(String[] args) {
      
        StringBuilder sb =  new StringBuilder ("Hello");
        sb.append ("World");
        System.out.println("After append: " + sb);
        sb.insert (6, "Java");
        System.out.println("After insert : " + sb);
        sb.replace(6, 10, "C++");
        System.out.println("After replace: " + sb );
        sb.delete(6, 10);
        System.out.println("After delete: " + sb );
        sb.reverse();
        System.out.println("After reverse: " + sb );
        sb.reverse();
        System.out.println("To String: " + sb.toString());
        String name = sb.toString();




//         System.out.println(\===StringBufferExample ===);
//         StringBuffer sbuf = new StringBuffer("Welcome");
//         sbuf.append ("User");
//         System.out.println("After append :" + sbuf);

String address = "123,Main St,  Anytown, USA";
address = "456 Oak St , Anytown, USA" ;

// Reasing a StringBuilder no 1
sb = new StringBuilder ("Hello, World");

//Reasing a StringBuilder no 2 
sb. setLength(0);
sb.append ("ABC");
System.out.println(sb);



// For Loop
System.out.println("===For loop Example===");

for (int i = 1; i <=5; i++){
    System.out.println(i); //print number from 1 to 5

}

// 
System.out.println("===while loop example===");
int j = 10;
while (j<= 5) {
    System.out.println(j++);
}
// Do-while loop
System.out.println("===Do- while loop example");
int k = 1;
do{
    System.out.println(k);
    k++;
} while (k <= 5);

//Enhanced For Loop
System.out.println("===Enhanced For Loop===");
int[] numbers = {1, 2, 3, 4, 5};
for (int v : numbers) {
    System.out.println(v); //prints elements of the array
}

// Break statement Example
System.out.println("===using Break in a loop===");
for (int i = 1; i <= 10; i += 2) {
    if (i == 5) {
        break ; // exits the loop when l equals 5
    }
    System.out.println(i); // prints numbers 1 to 4, then exits the loop
}

// Continue statement Example
System.out.println("===using Break in a loop===");
for (int i = 1; i <= 10; i++) {
    if (i == 5) {
        continue; // skips printing 5
    }
    System.out.println(i); // prints numbers 1 to 4, except 5
}



}
}
