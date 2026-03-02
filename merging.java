// merging two arrays
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a , b , c , u = 0, v = 0 , w = 0;
        System.out.println("enter the sizes of first and second array");
        a = sc.nextInt();
        b = sc.nextInt();
        c = a+b;
        int A[] = new int[a];
        int B[] = new int[b];
        int C[] = new int[c];
        int i;
        System.out.println("enter first array sorted elements ");
        for(i=0; i<a; i++)
        {
            A[i] = sc.nextInt();
        }
        System.out.println("enter second array sorted elements");
        for(i=0; i<b; i++)
        {
            B[i] = sc.nextInt();
        }
        while(u<a && v<b)
        {
            if(A[u] < B[v])
            C[w++] = A[u++];
            else
            C[w++] = B[v++];
        }
        while(u<a)
        C[w++] = A[u++];
        while(v<b)
        C[w++] = B[v++];
        System.out.println("resultant array is");
        for(i=0; i<c; i++)
        {
            System.out.print(C[i] + " ");
        }
    }
}
            
            
            
            
            
            
            
            