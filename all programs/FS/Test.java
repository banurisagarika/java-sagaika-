// // // // // // create a functional interface name greetings and has a method greet containing the
// // // // // //  one argument(String) which returns that string with lambda and without using lambda. 
// // // // // @FunctionalInterface
// // // // // public interface greetings {
// // // // //     void greet(String s); 
// // // // // }

// // // // // class example{
// // // // //     public static void main(String[] args){
// // // // //         greetings greet = (s) -> "Hello " + s;
// // // // //         System.out.println(greet.greet("World"));  // Output: Hello World

// // // // //         greetings greet2 = (s) -> System.out.println(s+"World");
// // // // //          // Output: Hello World
// // // // //          System.out.println(greet2);

// // // // //     }
// // // // // }
    

// // // // import java.util.function.*;

// // // //  class Tourist {

// // // //  public Tourist(double distance) {

// // // //  this.distance = distance;

// // // //  }

// // // //  public double distance;

// // // //  }

// // // //  public class Lifeguard {

// // // //  private void saveLife(Predicate<Tourist> canSave, Tourist tourist) {

// // // //  System.out.print(canSave.test(tourist) ? "Saved" : "Too far");  // y1

// // // //  }

// // // //  public final static void main(String... sand) {

// // // //  new Lifeguard().saveLife(s -> s.distance<4, new Tourist(2));  // y2

// // // //  }

// // // //  }
// // // public class Test {

// // //     final int x;  
  
// // //         Test(){       
  
// // //           x=10;
  
// // //            System.out.print(x+" ");
  
// // //           }
  
// // //           Test(int y){  x=20;		 System.out.print(x+" ");    }
  
     
  
// // //   public static void main(String[] args) 	{
  
// // //               Test t=new Test(30);
  
// // //       }
  
// // //   }
// // public class Main {

// //     public static void main(String[] args) {

// //         Predicate<String> startsWithA = str -> str.startsWith("A");

// //         Predicate<String> endsWithX = str -> str.endsWith("X");



// //         Predicate<String> combined = startsWithA.and(endsWithX);



// //         System.out.println(combined.test("AppleX"));

// //     }

// // }

// // Question 4Answer
// import java.util.function.Predicate;



// public class Main {

//     public static void main(String[] args) {

//         Predicate<String> startsWithA = str -> str.startsWith("A");

//         Predicate<String> endsWithX = str -> str.endsWith("X");



//         Predicate<String> combined = startsWithA.and(endsWithX);



//         System.out.println(combined.test("AppleX"));

//     }

// }

import java.util.function.Predicate;



public class Test {

    public static void main(String[] args) {

        StringBuilder numbers = new StringBuilder("0123456789");

numbers.delete(2, 8);

numbers.append("-").insert(2, "+");

System.out.println(numbers);}

}