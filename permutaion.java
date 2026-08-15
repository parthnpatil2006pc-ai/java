import java.util.Scanner;

public class permutaion {
    public static void combination(String str,int s,String c){
        if(str.length()==0){
            System.out.println(c);
            return ;
        }
        for(int i = 0; i<str.length();i++){
            char curr = str.charAt(i);
            String newstr = str.substring(0,i) + str.substring(i+1);
            combination(newstr, s+1, c+curr);
        }
        
         
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the string : ");
        String str = sc.next();
        // System.out.println(combination(str, 0, ""));
        combination(str, 0, "");
    }
}
