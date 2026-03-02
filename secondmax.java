// finding second largest element in the array
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array ");
        int n = sc.nextInt();
    int a[] = new int[n];
    int i , first = 0 , second = 0;
    System.out.println("enter array elements");
    for(i=0; i<n; i++)
    {
        a[i] = sc.nextInt();
    
    }
    for(i=0; i<n; i++)
    {
        if(a[i] > first)
        first = a[i];
    }
    for(i=0; i<n; i++)
    {
        if(a[i]>second && a[i]!=first)
        second = a[i];
    }
    System.out.println("second largest element in the array is = " + second);
    }
}