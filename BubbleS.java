import java.util.Scanner;

public class BubbleS {
    public static void InsertArray(int array[],int size){
        for(int i =0;i< size;i++){
            Scanner sc = new Scanner(System.in);
            System.out.print("element "+(i+1)+" :");
            
            array[i]=sc.nextInt();
        }
    }
    public static void DisArray(int array[],int size){
        for(int i =0;i< size;i++){
            
            System.out.print(array[i]);
            System.out.println("element "+(i+1)+" : "+ array[i]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size of array : ");
        int size = sc.nextInt();
        int A[] = new int[size];
        System.out.println("enter the elenment of array : ");
        InsertArray(A, size);
        DisArray(A, size);
        //BBuble sorting
        for(int i= 0;i<size-1;i++){
            for(int j= 0;j<size-1-i;j++){
                if(A[j]>A[j+1]){
                    int te = A[j];
                    A[j]= A[j+1];
                    A[j+1]= te;
                }
            }
        }
        DisArray(A, size);
    }
}
