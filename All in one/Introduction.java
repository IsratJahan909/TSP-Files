import javax.management.openmbean.OpenMBeanConstructorInfoSupport;
import javax.sound.sampled.SourceDataLine;
import javax.swing.plaf.basic.BasicInternalFrameTitlePane.SystemMenuBar;

public class Introduction {
   public static void main(String[] args) {


      // 1.Variable Declaration & Intilaization
      int age = 25; // primitive type
   Integer age2 = 50; // eti object type. calculation kora jay.

   byte a = 100;
   Byte a1 = 100;

   short b = 2000;
   Short b1 = 2000;

   long c = 123456789L;
   Long c1 = 123456789L;

   float pi = 3.14f;
   Float pil = 3.14f;
   
   double gpa = 8.56;
   Double gpa1 = 8.56;

   char grade = 'A';
   Character grade1 = 'A';

   boolean isPassed = true;
   Boolean idPassed1 = true;

   String name = "Alice";

   System.out.println("Name:" + name + ",Age:" + age);

   // 2. String Concatination
   String firstName = "John";
   String lastName = "Doe";
   String fullName = firstName + " " + lastName;
   System.out.println("Full Name:" + fullName);

   // 3. Arithmetic Operators
   int x = 10, y = 3;
   System.out.println("x + y =" + (x + y));
   System.out.println("x - y =" + (x - y));
   System.out.println("x * y =" + (x * y));
   System.out.println("x / y =" + (x / y));
   System.out.println("x % y =" + (x % y));


   double z = 10, n = 3;
   System.out.println("x + y =" + (x + y));
   System.out.println("x - y =" + (x - y));
   System.out.println("x * y =" + (x * y));
   System.out.println("x / y =" + (x / y));
   System.out.println("x % y =" + (x % y));

   // Relational (Comparion ) Operators

   System.out.println("\\nRelational Operators;");
   System.out.println("x == y:" + (x == y)); //Equal to
   System.out.println("x != y:" + (x != y));
   System.out.println("x > y:" + (x > y));
   System.out.println("x < y:" + (x < y));
   System.out.println("x >= y:" + (x >= y));
   System.out.println("x <= y:" + (x <= y));

   //4.Assignment Opertors
   int g = 5;
   g -= 1;
   g += 3;
   g *= 3;
   g /= 3;
   g %= 2;
   g = g + 1;
   g = g - 1;
   System.out.println("After += ; " + g);

   // 3.Logical Operator
   int s=5, e=7;
   System.out.println("/nLogical Operator");
   System.out.println("s && e: " + (s == e && s < e));// AND
   System.out.println("s || e: " + (s >= e && s > e)); // Or
   System.out.println("!s: " + (!(s < e))); // NOT Equal. equation ja hobe tar ulto uttor dibe. eti diye biporit or ulta bujhay... 

   //5. Unary Operators 
   int d = 5;
   System.out.println( "/nUnary Operators" );
   System.out.println("++d: " + (++d)); //pre-increment
   System.out.println("d++: " + (d++)); //post-increment
   System.out.println("d after post-increment: " + d);
   System.out.println("--d: " + (--d));//pre-decrement
   System.out.println("d--: " + (d--));//post-drcrement
   System.out.println("d after post-decrement: " + d);
   System.out.println("!true: " + (!true));// logical not

   // 6. Bitwise Operators
   System.out.println("/nBitwise Operators");
   int l = 5, m = 3; // 0101 and 0011 in Binary
   System.out.println("l & m :" + (l & m)); //And
   System.out.println("l | m :" + (l | m));// Or
   System.out.println("l ^ m :" + (l ^ m)); // XOR
   System.out.println("~e :" + (~e)); //Compliment
   System.out.println("e << ll:" + (l << m)); //left shift
   System.out.println("l >> m :" + (l >> m)); //Right shift
   System.out.println("l >>> m :" + (l >>> m)); //Unsigned right  shift

   // 7.Ternary Operator
   System.out.println("/nTernary Operator");
   a = 5;
   b = 7;
   int result = (a > b ?  100 : 200);
   System.out.println("Ternary Result (a > b ? 100 : 200):" + result);

   // 8. Instanceof Operator
   System.out.println("/nInstanceof Operator:");
   String str = "Hello";
   Object val = 5;
   System.out.println("str instanceof String :" + (str instanceof String ));// True
   System.out.println("str instanceof String :" + (val instanceof String )); //true

   //val data type change korte pare. tai check korar jnno Instance of use hoy...






   // logical and a 2 ta true hole true
   // or a jekono 1 ta true hole true
   // not jeno akta true hole  




      

   }

   

   
}

// Ctrl Space to bring the public static void main (string[]args)

// sout to bring system.out.printIn("Hello World");
// java data type dui dhoroner primitive data type , non primitive data type.
// primitive hoche jara object type. primitive 8 dhorener data type ache.
// float + long rakha jay javay string type value "" a hobe. tobe char ar moodhe
// single value rakha jay'A'