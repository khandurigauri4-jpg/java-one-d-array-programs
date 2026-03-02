// binary search
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array");
       int n = sc.nextInt();
    int ele;
        int a[] = new int[n];
        int i;
        System.out.println("enter array elements ");
        for(i=0; i<n; i++)
        {
            a[i] = sc.nextInt();
        }
        System.out.println("enter element to search");
        ele = sc.nextInt();
            int l = 0 , u = n-1;
            int mid;
            int temp = 0;
            while(l<=u)
            {
                mid = (l+u)/2;
                if(a[mid] == ele)
                {
                    temp = 1;
                    break;
                }
                else if(a[mid] > ele)
                u = mid - 1;
                else
                l = mid+1;
            }
            if(temp == 1)
            System.out.println("found");
            else
            System.out.println("not found");
    }
}
            
            
            