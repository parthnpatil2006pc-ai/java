import java.util.ArrayList;
import java.util.Scanner;

public class Subset {

    public static void subset(int n,ArrayList<Integer> s){
        if (n==0) {
            for(int i = 0 ; i < s.size(); i++){
                System.out.print(s.get(i)+ " ");
            
            }
            System.out.println();
           
            return;
        }
        s.add(n);
        subset(n-1, s);
        
        s.remove(s.size()-1);
        subset(n-1, s);
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the n : ");
        int n = sc.nextInt();
        ArrayList<Integer> subset = new ArrayList<>();
        System.out.println("numbers of the way are : ");
         
        subset(n, subset);

    }
}
