public class ShiftanElement {
   
    


    public static void main(String[] args) {
      int arr[]={1,2,3,4,5};
      int n=arr.length;
      int temp=arr[n-1];
      for(int j=n-1;j>=1;j--){
      arr[j]=arr[j-1];
      
  }
  arr[0]=temp;
  for(int i=0;i<n;i++){
    System.out.println(arr[i]);
  }
    }
}
    

