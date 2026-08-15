import java.util.Scanner;

public class PartyInvite {
    public static int ways(int g){
        if(g<=1){
            return 1;
        }
        return ways(g-1)+(g-1)* ways(g-2);
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of the guests : ");
        int g = sc.nextInt();
        System.out.println("numbers of the way are : ");
        System.out.println(ways(g));
    }
}
