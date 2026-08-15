import java.util.*;

public class Rhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter height:");
        int h= sc.nextInt();
        for(int i=1;i<=h;i++){
                for(int j=1;j<=(h-i);j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=h;j++){
                    System.out.print("*");
                }
                System.out.println("\n");
        }
    }
}