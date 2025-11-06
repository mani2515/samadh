import java.util.*;
public class insertionsort {
    public static void Insertionsort(int[] arr,int n){
        for(int i=1;i<n;i++){
            int k = arr[i];
             int j = i-1;
            while(j>=0 && k<arr[j]){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = k;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        Insertionsort(arr, n);
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
    
}
