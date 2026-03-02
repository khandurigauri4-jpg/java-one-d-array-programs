// linear search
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

            int temp = 0;
            for(i=0; i<n; i++)
            {
                if(a[i] == ele)
                {
                    temp = 1;
                    break;
                }
            }
            if(temp == 1)
            System.out.println("found");
            else
            System.out.println("not found");
    }
}
            
            
            