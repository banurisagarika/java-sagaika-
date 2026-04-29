// // // // File: RandomFile.java (No public class)
// // // class Animal {
// // //     public static void main(String[] args) {
// // //         System.out.println("Animal makes a sound");
// // //     }
// // // }

// // // class Dog {
// // //     void bark() {
// // //         System.out.println("Dog barks");
// // //     }
// // // }
// // // class Animal {
// // //     void animal() { 
// // //        System.out.println("Animal makes a sound");
// // //    }
// // // }

// // // class Dog {
// // //    void bark() {
// // //        System.out.println("Dog barks");
// // //    }
// // // }
// // // public class NoStaticMain {
// // //     public void main(String[] args) { // ❌ Missing 'static'
// // //         System.out.println("Main without static.");
// // //     }
// // // }


// // // First class with main method
// // class FirstClass {
// //     public static void main(String[] args) {
// //         System.out.println("Inside FirstClass main method.");
// //     }
// // }

// // // Second class with main method
// // class SecondClass {
// //     public static void main(String[] args) {
// //         System.out.println("Inside SecondClass main method.");
// //     }
// // }

// // // Third class with main method
// // class ThirdClass {
// //     public static void main(String[] args) {
// //         System.out.println("Inside ThirdClass main method.");
// //     }
// // }
 import java.time.LocalDate;
 import java.time.LocalDateTime;
 import java.time.Period;
 import java.time.format.DateTimeFormatter;
 import java.time.format.FormatStyle;
 import java.util.*;

//     class oca1{

//         public static void main(String[] args){

// 		List<Integer> ages = new ArrayList<>();

// 		ages.add(Integer.parseInt("5"));

//     		ages.add(Integer.valueOf("6"));

// 	    	ages.add(7);

// 		ages.add(null);

// 		for (int age : ages) System.out.print(age);

//         }

//     }
public class Mutant {

	public static void main(String[] args){
		int count = 10;

List<Character> chars = new ArrayList<>();

do {

	chars.add('a');

	for (Character x : chars) count -=1;

} while (count > 0);

System.out.println(chars.size());

}}
