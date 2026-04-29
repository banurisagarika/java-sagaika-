import java.util.*;
class nonoverlappingsubstrings {
    static void generateSplits(String s, String current, int start){
        if (start == s.length()){
            System.out.println(current);
            return;
        }
        for (int i=s.length()-1;i>=start;i--){
            String newCurrent=current + "{" + s.substring(start, i + 1) + "}";
            generateSplits(s, newCurrent, i + 1); 
        }
    }
    
    static void findAllSplits(String s) {
        generateSplits(s, "", 0);
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        findAllSplits(input);
    }
}
