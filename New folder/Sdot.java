import java.util.*;
class Sdot {
    public static void dfs(ArrayList<ArrayList<Integer>> graph,int ele,boolean vis[]){
        vis[ele]=true;
        System.out.print(ele+" ");
        for(int a:graph.get(ele)){
            if(vis[a]==false){
                 dfs(graph,a,vis);
            }
           
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int V=sc.nextInt();
        int E=sc.nextInt();
        ArrayList<ArrayList<Integer>> graph=new ArrayList<>();
        for(int i=0;i<V;i++){
            graph.add(new ArrayList<>());
        }
        boolean arr[]=new boolean[V];
        for(int i=0;i<E;i++){
            System.out.print("Enter source ");
            int S=sc.nextInt();
             System.out.print("Enter desti ");
            int D=sc.nextInt();
            graph.get(S).add(D);
            graph.get(D).add(S);
        }
        dfs(graph,0,arr);
    }
}
