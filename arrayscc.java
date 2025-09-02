import java.util.*;
public class arrayscc {
    public static void update(int marks[]){
        for(int i=0;i<marks.length;i++){
            marks[i]=marks[i]+1;
        }
    }
    public static int binarySearch(int marks[], int key){
        int start=0 ; int end=marks.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(marks[mid]==key){
                return mid;
            }if(marks[mid]<key){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }return-1;
    }
    
   
    
    public static int linearSearch(int marks[], int key){
        for(int i=0; i<marks.length; i++){
            if(marks[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void reverse(int marks[]){
        int start=0; int end=marks.length-1;
        while(start<end){
            int temp=marks[start];
            marks[start]=marks[end];
            marks[end]=temp;
            start++;
            end--;
        }
    }
    public static void subarray(int marks[]){
        int total=0;
        for(int i=0; i<marks.length;i++){
            for(int j=i; j<marks.length;j++){
                int sum=0;
                for(int k=i; k<=j;k++){
                    System.out.print(marks[k]+" ");
                    sum+=marks[k];
                    
                }
                System.out.println("=> Sum: " + sum);
                total++;
                System.out.println();
            }
        } 
        System.out.println("total subarrays: " + total);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int marks[]={10,20,30,40};
        subarray(marks);
        // reverse(marks);
        // for(int i=0;i<marks.length;i++){
        //     System.out.print(marks[i]+" ");
        }

//         int key=50;
//         int index=linearSearch(marks, key);
//         if(index==-1){
//             System.out.println("key not found");
//         } else {
//             System.out.println("key found at index " + index);
//         }
// System.out.println("key is found at index:"+binarySearch(marks,key));
//         // update(marks);
        // for(int i=0;i<marks.length;i++){
        //     System.out.println(marks[i]);
        // }
//         int marks[]=new int[100];
//         System.out.println("length of array "+marks.length);
//         marks[0]=sc.nextInt();
//         marks[1]=sc.nextInt();
//         marks[2]=sc.nextInt();
// System.out.println("array 0 value is "+marks[0]);
// System.out.println("array 1 value is "+marks[1]);   
// System.out.println("array 2 value is "+marks[2]);
// marks[2]=3;
// System.out.println("array 2 value is " + marks[2]);

    }

