import java.util.Scanner;

public class MazePath {
    public static int path(int i,int j, int m,int n){
        if(i == m-1|| j== n-1){
            return 1;
        }
        return path(i+1, j, m, n)+path(i, j+1, m, n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of maze ......");
        System.out.print("length : ");
        int m = sc.nextInt();
        System.out.print("breath : ");
        int n = sc.nextInt();
        System.out.println(path(00, 00, m, n));
    }
    
}
