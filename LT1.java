import java.util.*;

public class LT1 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n=scn.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scn.nextInt();
        }
        int target=scn.nextInt();
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            int ans=target-arr[i];

            if(map.containsKey(ans)){
                System.out.println(map.get(ans) +" " +  i);
            }
            map.put(arr[i], i);
        }
        scn.close();
    }
}