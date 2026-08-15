import java.util.*;
public class daimond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter height:");
        int h= sc.nextInt();
        // for(int i=1;i<=h;i++){
        //         for(int j=1;j<=(h-i);j++){
        //             System.out.print(" ");
        //         }
        //         for(int j=i;j>=1;j--){
        //             System.out.print("*");
        //         }
        //         for(int j=2;j<=i;j++){
        //             System.out.print("*");
        //         }
        //         System.out.println("\n");
        // }
        // for(int i=h;i>=1;i--){
        //         for(int j=1;j<=(h-i);j++){
        //             System.out.print(" ");
        //         }
        //         for(int j=2;j<=i;j++){
        //             System.out.print("*");
        //         }
        //         for(int j=i;j>=1;j--){
        //             System.out.print("*");
        //         }
        //         System.out.println("\n");

        // alter4native route
        for(int i=1;i<=h;i++){
                for(int j=1;j<=(h-i);j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=2*i-1;j++){
                    System.out.print("*");
                }
                System.out.println("\n");
            }
            for(int i=h;i>=1;i--){
                    for(int j=1;j<=(h-i);j++){
                        System.out.print(" ");
                    }
                    for(int j=1;j<=2*i-1;j++){
                        System.out.print("*");
                    }
                    System.out.println("\n");
                }
    }
}