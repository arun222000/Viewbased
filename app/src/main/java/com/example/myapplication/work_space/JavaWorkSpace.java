//package com.example.myworkspace;
//
//public class Palindrome {
//    public static void main(String[] args) {
//        String name = "malayalam";
//        String rev = "";
//        for (int i = name.length() - 1; i >= 0; i--) {
//            rev = rev + name.charAt(i);
//        }
//        if(name.equals(rev)){
//            System.out.println("This is Palindrome");
//        }
//        else{
//            System.out.println("This is not Palindrome");
//        }
//    }
//}
//
//
//public class Factorial {
//    // Recursive method to calculate factorial
//    public static int factorial(int n) {
//        if (n == 0) {
//            return 1;  // Base case: 0! = 1
//        }
//        return n * factorial(n - 1);  // Recursive case
//    }
//    public static void main(String[] args) {
//        int number = 5;  // Example input
//        int result = factorial(number);
//        System.out.println("Factorial of " + number + " is: " + result);
//    }
//}
//
//
//
//public class JavaBasicsExample {
//    // Member variable
//    private String name;
//
//    // Constructor
//    public JavaBasicsExample(String name) {
//        this.name = name;
//    }
//
//    // Method to demonstrate string manipulation
//    public void demonstrateString() {
//        String greeting = "Hello, " + name + "!";
//        System.out.println(greeting);
//
//        // String methods
//        System.out.println("Length: " + greeting.length());
//        System.out.println("Uppercase: " + greeting.toUpperCase());
//        System.out.println("Contains 'Java': " + greeting.contains("Java"));
//    }
//
//    // Main method
//    public static void main(String[] args) {
//        // Variable declarations
//        int number = 10; // Integer
//        double decimal = 5.5; // Double
//        boolean isJavaFun = true; // Boolean
//        char letter = 'A'; // Character
//
//        // Array of integers
//        int[] intArray = {1, 2, 3, 4, 5};
//
//        // Array of Strings
//        String[] stringArray = {"Java", "Python", "C++"};
//
//        // Conditional statements
//        if (isJavaFun) {
//            System.out.println("Java is fun!");
//        } else {
//            System.out.println("Java is not fun.");
//        }
//
//        // Looping through intArray
//        System.out.println("\\nInteger Array:");
//        for (int i = 0; i < intArray.length; i++) {
//            System.out.println("Element at index " + i + ": " + intArray[i]);
//        }
//
//        // Looping through stringArray
//        System.out.println("\\nString Array:");
//        for (String language : stringArray) {
//            System.out.println(language);
//        }
//
//        // Creating an instance of the class
//        JavaBasicsExample example = new JavaBasicsExample("John");
//        example.demonstrateString();
//
//        // Using switch statement
//        int day = 3;
//        switch (day) {
//            case 1:
//                System.out.println("Monday");
//                break;
//            case 2:
//                System.out.println("Tuesday");
//                break;
//            case 3:
//                System.out.println("Wednesday");
//                break;
//            default:
//                System.out.println("Invalid day");
//                break;
//        }
//    }
//}
//
//public class LoopAndConditionalExample {
//    public static void main(String[] args) {
//// Example of a for loop with a conditional statement
//        System.out.println("For Loop with Conditional Statement:");
//        for (int i = 1; i <= 10; i++) {
//            if (i % 2 == 0) { // Check if the number is even
//                System.out.println(i + " is even.");
//            } else {
//                System.out.println(i + " is odd.");
//            }
//        }
//
//        // Example of a while loop
//        System.out.println("\\nWhile Loop:");
//        int count = 1;
//        while (count <= 5) {
//            System.out.println("Count is: " + count);
//            count++; // Increment the count
//        }
//
//        // Example of a do-while loop
//        System.out.println("\\nDo-While Loop:");
//        int num = 1;
//        do {
//            System.out.println("Number is: " + num);
//            num++;
//        } while (num <= 3); // Loop continues as long as num is less than or equal to 3
//    }
//}