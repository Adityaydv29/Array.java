public class ExtremeElement {
     static int[]getextreme(int[]arr){
        int n=arr.length;
        int []newarray=new int[n];
        for(int i=0;i<n;i+=2){
         for(int j=1;j<n;j++){
           newarray[i]=arr[j]; 
         }  
            
        }
       for(int i=1;i<n;i+=2){
        for(int j=n-1;j>=0;j-=2){
            newarray[i]=arr[j];
        }
       
       }

          return newarray;
     
        }


    
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
       getextreme(arr);
       for(int var:getextreme(arr)){
        System.out.println(var);
       }
    }
}
