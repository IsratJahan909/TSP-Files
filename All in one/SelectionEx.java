public class SelectionEx  {
    public static void main(String[] args) {
    
        // Example for 'if' Statement
        int x = 10, y = 3, z = 4;
        System.out.println("Example of 'if' statement: " );
        if (x > 5 && y > 5 || z <5 && y < 5)// true {
            System.out.println("x is greater than 5");


         // Example for 'else-if' Ladder
         int k = 80;

        System.out.println("\nExample of 'else-if' ladder:");
        if (z > 15) {
            System.out.println("k is greater than 10");
        } else if (z > 5) {
            System.out.println("z is greater than 5 but less than or equal to 18");
        } else {
            System.out.println("z is less than or equal to 5");
        }

        // Example for switch statement
        int day = 3;
        String dayName;
        System.out.println("/nExample of switch statement:");
        switch (day){
            case 1:
            dayName = "Monday";
            break;
            case 2:
            dayName = "Tuesday";
            break;
            case 3:
            dayName = "Wednesday";
            break;
            case 4:
            dayName = "Thusday";
            break;
            case 5:
            dayName = "Friday";
            break;
            case 6:
            dayName = "Saturdsay";
            break;
            case 7:
            dayName = "Sunday";
            break;
           default:
            dayName = "Invalid day";
            break;
        }
        System.out.println(" Day : " + day + " is " + " DayName ");


        //Short form of swith case

        day = 4;
        System.out.println("\nexample of 'switch' expression");
        dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid day";

        };

        //Example for Nested if statements
        int a = 11, b = 5;
        System.out.println("\nExample for Nested if statements");
        if (a > 10){
            if (b > 15) {
                System.out.println("Both a and b are greater than their thresholds");
            } else {
                System.out.println("a is a greater than 10, but b is not greater than 15");
            }
        } else {
            System.out.println("a is not greater than 10");
        }

        // 
        }





    }






            




// ampresent sob true hole true hobe. noyto false