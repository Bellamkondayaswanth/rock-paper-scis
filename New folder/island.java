import java.util.*;
public class island {
   
    public static int islands(String grid[][]){
        int r=grid.length;
        int co=grid[0].length;
        int count=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c0;j++){
                if(grid[i][j].equals(1)){
                    count++;
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }
    public static void dfs(String grid[][],int i,int j){
        if(i<=0||j<=0||grid[i][j].equals(0)){
            return;
        }
        grid[i][j]="0";
        dfs(grid,i,j+1);
        dfs(grid,i,j-1);
        dfs(grid,i+1,j);
        dfs(grid,i-1,j);
        
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String arr[]={{"1","1","1","0"},
        {"0","1","1","0"},
        {"0","0","0","0"},
        {"1","1","0","1"}};
        System.out.println(islands(arr));
    }
}
