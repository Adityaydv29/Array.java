import java.util.HashMap;

public class ModeOfArray {
    
     static void getmode(int[]arr){
        HashMap<Integer, Integer> freq=new HashMap<>();
        for(int num:arr){
            freq.put(num, freq.getOrDefault(num, 0)+1);
            
        }
        for(int k:freq.keySet()){
            System.out.println(k+"-->"+freq.get(k));
         
            }
        int maxkey=-1;
        int maxvalue=-1;
        for(int key:freq.keySet()){
            int currentkey=key;
            int currentkeyfreq=freq.get(key);
            if(currentkeyfreq>maxvalue){
              maxkey=currentkey;
              maxvalue=currentkeyfreq;
            }
            

        }
            System.out.println(maxkey);
    }
    public static void main(String[] args) {
         int []arr={1,2,2,3,3,3,4,4,4,4,};
         getmode(arr);
    }
    
}
