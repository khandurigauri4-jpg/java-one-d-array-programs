// insertion
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array");
       int n = sc.nextInt();
    
        int a[] = new int[n+1];
        int i;
        System.out.println("enter array elements ");
        for(i=0; i<n; i++)
        {
            a[i] = sc.nextInt();
        }
            int pos;
            System.out.println("enter position of insertion and element to insert");
            pos = sc.nextInt();
            int ele = sc.nextInt();
            for(i=n-1; i>=pos; i--)
            {
                a[i+1] = a[i];
                
            }
a[pos] = ele;
            System.out.println("new array is");
            for(i=0; i<n+1; i++)
            {
                System.out.print(a[i] + " ");
            }
    }
}
            
            
            