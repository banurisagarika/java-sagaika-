import java.util.*;

class Student {
    String name;
    int rollNo;
    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
}

class Marks {
    int math;
    int phy;
    int chem;
    Marks(int math, int physics, int chemistry) {
        this.math = math;
        this.phy = physics;
        this.chem = chemistry;
    }
    void displayGrades(){
        System.out.println("Math" + getGrade(math));
        System.out.println("Physics" + getGrade(phy));
        System.out.println("Chemistry" + getGrade(chem));
    }

    private String getGrade(int score) {
        if (score > 60) return "A";
        else if (score >= 40) return "B";
        else return "C";
    }
}

public class MainProgram {
    static Scanner sc=new Scanner(System.in);
    static Map<Integer, Student> studentMap = new HashMap<>();
    static Map<Integer, Marks> marksMap = new HashMap<>();

    public static void main(String[] args) {
        
        while (true) {
            System.out.println("op:");
            System.out.println("1 Enter student");
            System.out.println("2 Enter marks");
            System.out.println("3 Display grades");
            System.out.println("4 Exit");

            int op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    enterstudents();
                    break;
                case 2:
                    enterMarks();
                    break;
                case 3:
                    displayGrades();
                    break;
                case 4:
                    System.out.println("exit program.");
                    return;
                default:
                    System.out.println("invalid");
            }
        }
    }

    static void enterstudents() {
        while (true) {
            System.out.print("Do you want to enter student");
            String response = sc.nextLine().trim().toLowerCase();
            if (response.equals("no")) break;

            System.out.print("enter student name: ");
            String name = sc.nextLine();
            System.out.print("enter roll number: ");
            int rollNo = sc.nextInt();
            sc.nextLine();

            studentMap.put(rollNo, new Student(name, rollNo));
            System.out.println("added");
        }
    }

    static void enterMarks() {
        System.out.print("enter rollno: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        if (!studentMap.containsKey(rollNo)) {
            System.out.println("student no");
            return;
        }

        System.out.print("math marks: ");
        int math = sc.nextInt();
        System.out.print("phy marks: ");
        int physics = sc.nextInt();
        System.out.print("chem marks: ");
        int chemistry = sc.nextInt();
        sc.nextLine();

        marksMap.put(rollNo, new Marks(math, physics, chemistry));
        System.out.println("marks done");
    }

    static void displayGrades() {
        System.out.print("rollno: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        if (!studentMap.containsKey(rollNo)) {
            System.out.println("student not found.");
            return;
        }
        if (!marksMap.containsKey(rollNo)) {
            System.out.println("marks no");
            return;
        }

        System.out.println("grades"+studentMap.get(rollNo).name);
        marksMap.get(rollNo).displayGrades();
    }
}




























// we  should have 2 classes in a java program 1. student with name, rollno 2. marks with subjects lets say 3 subjects math, physics,chemistry
// in main program public class we have to ask options 1,2,3 and 4
// 1- for students entering ( ask yes or no if yes start entering the students info until "no" option)
// 2- ask for student id and enter the marks for that student to the subjects present
// 3- ask for the student id and give the grades for each subject maximum 100 marks if marks>60 then A grade 40-60 B grade below 40 c grade


