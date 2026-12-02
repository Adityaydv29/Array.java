//package ArrayManipulation;

public class ShiftElementBy1Pos {
    static void getshift(int[]arr){
  int n=arr.length;
  int temp=arr[n-1];
   for(int i=n-1;i>0;i--){
    arr[i]=arr[i-1];
    
   // System.out.println(arr[i]);
    

   }
   arr[0]=temp;
   
    }


   public static void main(String[] args) {
    int[]arr={1,2,3,4};
    getshift(arr);

    for(int k:arr){
    System.out.println(k);
   }

   }
}
