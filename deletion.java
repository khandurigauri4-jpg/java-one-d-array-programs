// deletion
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array");
       int n = sc.nextInt();
    
        int a[] = new int[n];
        int i;
        System.out.println("enter array elements ");
        for(i=0; i<n; i++)
        {
            a[i] = sc.nextInt();
        }
            int pos;
            System.out.println("enter position of deletion");
            pos = sc.nextInt();
            for(i=pos+1; i<n; i++)
            {
                a[i-1] = a[i];
                n--;
            }

            System.out.println("new array is");
            for(i=0; i<n; i++)
            {
                System.out.print(a[i] + " ");
            }
    }
}
            
            
            