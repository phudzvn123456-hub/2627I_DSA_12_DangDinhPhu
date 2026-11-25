import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;
public class bai5_week11 {
    public static void cach1(int[] a,int[] b){
        HashMap<Integer,Integer> set=new HashMap<>();
        for (int x :a){
            set.put(x,set.getOrDefault(x,0)+1);
        }
        int[] c=new int[b.length];
        int count=0;
        for (int x :b){
            int sl=set.getOrDefault(x,0);
            if (sl>0){
                set.put(x,sl-1);

            }else if (sl==0){
                c[count]=x;
                count++;
                set.put(x,-1);
            }

        }
        Arrays.sort(c,0,count);
        for(int i=0;i<count;i++){
            System.out.println(c[i]);
        }
    }
    public static void cach2(int[] a,int[]b){
        Arrays.sort(a);
        Arrays.sort(b);
        int n=a.length;
        int m=b.length;
        int i=0;
        int j=0;
        List<Integer> arr=new ArrayList<>();
        while (i<n && j<m) {
            if (a[i]>b[j]) {
                if (arr.isEmpty() || arr.get(arr.size()-1)!=b[j]) arr.add(b[j]);
                j++;
            }else if(a[i]==b[j]){
                i++;
                j++;
            }else if (a[i]<b[j]){
                i++;
            }
        }
        while (j<m) {
            if (arr.isEmpty() || arr.get(arr.size()-1)!=b[j]) arr.add(b[j]);
            j++;
            
        }
        for (int x :arr){
            System.out.println(x);
        }
    }
    public static void cach3(int[] a,int[] b){
        int minB=b[0];
        int maxB=b[0];
        for (int x:b){
            if (x<minB) minB=x;
            if (x>maxB) maxB=x;
        }
        int size=maxB-minB+1;
        int[] mang1=new int[size];
        int[] mang2=new  int[size];
        List<Integer> arr=new ArrayList<>();
        for (int x:a){
            if (minB<=x && x<=maxB) mang2[x-minB]++;
        }
        for (int x:b){
            mang1[x-minB]++;

        }
        for (int i=0;i<mang1.length;i++){
            if (mang1[i]>mang2[i]){
                System.out.println(i+minB);
            }
        }
    }
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] a = new int[n];
    for (int i = 0; i < n; i++) {
        a[i] = sc.nextInt();
    }
    int m = sc.nextInt();
    int[] b = new int[m];
    for (int i = 0; i < m; i++) {
        b[i] = sc.nextInt();
    }
    cach3(a, b);
    sc.close();
    }
}
