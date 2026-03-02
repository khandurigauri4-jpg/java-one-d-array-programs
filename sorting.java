// bubble sort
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
            int temp;
            for(i=0; i<n-1; i++)
            {
                for( int j = 0 ; j<n-i-1; j++)
                {
                    if(a[j] > a[j+1])
                    {
                        temp = a[j];
                        a[j] = a[j+1];
                        a[j+1] = temp;
                    }
                }
            }
            System.out.println("sorted array is");
            for(i=0; i<n; i++)
            {
                System.out.print(a[i] + " ");
            }
    }
}
            
            
            