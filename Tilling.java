import java.util.Scanner;

public class Tilling {
    public static int tile(int n , int m){
        if (n<m) {
            return 1;
        }else if(n==m){
            return 2;
        }
        return tile(n-m, m)+ tile(n-1, m);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter length : ");
        int n = sc.nextInt();
        System.out.print("enter breath : ");
        int m = sc.nextInt();
        System.out.println("no of the way arranging tiles are : ");
        System.out.println(tile(n, m));
    }
}
