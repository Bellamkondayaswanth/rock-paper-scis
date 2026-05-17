import java.util.*;

public class Hashmap {
    public static void main(String args[]){
        HashMap<String,Integer> map=new HashMap<>();
            map.put("India",120);
            map.put("us",34);
            map.put("china",115);
           /* System.out.println(map);
            if(map.containsKey("chna")){
                System.out.println("found");
            }
            else{
                System.out.println("no");
            }
            System.out.println(map.get("china"));*/ 
            for(Map.Entry<String,Integer> e: map.entrySet()){
                  System.out.println(e.getKey());
                  System.out.println(e.getValue());
            }
      } 
}
 