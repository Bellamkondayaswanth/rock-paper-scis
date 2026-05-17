import java.util.*;
public class hashset {
    public static void main(String[] args) {
        HashSet<Integer> set=new HashSet<>();
        set.add(1);
        set.add(3);
        set.add(8);
        
        Iterator it=set.iterator();
      while(it.hasNext()){
        System.out.println(it.next());
       
        
      }
        System.out.println(set);
      
    }
}
//next hasNext();
//firstly create a Iterator(implicit variable) ;
/* Iterator it=set.Iterator()
 * firstly it will be pointing to null;
 * so we have to move it by it.next();
 * to check we use it.hasNext();
 */
