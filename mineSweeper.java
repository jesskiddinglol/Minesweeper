
import java.util.Scanner;
public class mineSweeper
{
    static int [][] grid;
    static boolean [][] revealed;
    
    final static int rows = 10;
    final static int cols = 10;
    
   
    final static int mine = 8;
    static boolean lost = false;
    
    public static void main (String [] args) {
        
       grid = new int [rows][cols];
       revealed = new boolean [rows][cols];
       Scanner in = new Scanner (System.in);
       placeMines();
       //printCheatGrid();

       while(hasWon() == false) {
       drawGrid();
       input();
       
       if(hasWon() == true) {
           System.out.println("YOU WON!");
           break;
       } else if (lost == true) {
           drawGrid();
           System.out.println("THAT'S A MINE! YOU LOSE");
           break;
       }
       
        System.out.println();
    }
    
       
    }
    
    public static boolean hasWon () {
        for(int i = 0; i < rows; i ++) {
            for(int j = 0; j < cols; j++) {
                if(grid[i][j]!=mine && !revealed[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
    
    
    public static void input() {
          Scanner in = new Scanner (System.in);
          System.out.print("Type a row and column: ");
            String rc = in.nextLine();
            
            String rw = rc.substring(0, rc.indexOf(","));
            String column = rc.substring(rc.indexOf(",")+1, rc.length());

           int r = Integer.parseInt(rw);
           int c = Integer.parseInt(column);
           
           while(revealed[r][c] == true) {
               System.out.print("Invalid input. Try another move: ");
               rc = in.nextLine();
               rw = rc.substring(0, 1);
               column = rc.substring(2, 3);
               r = Integer.parseInt(rw);
               c = Integer.parseInt(column);
           }
            
           if(grid[r][c] == mine) {
               lost = true;
           }
         reveal(r, c);
    }
    
    public static void printCheatGrid() {
         System.out.print("   ");
        for(int i = 0; i < cols; i++) {
            System.out.print( i + " ");
        }
        System.out.println();
        System.out.println("   -------------------");
        for(int i = 0; i < grid.length; i++) {
            System.out.print(" " + i + "|");
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j]!= mine) {
                setBlock(i, j);
            }
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    
    public static void drawGrid() {
         System.out.print("   ");
        for(int i = 0; i < cols; i++) {
            System.out.print( i + " ");
        }
        System.out.println();
        System.out.println("   -------------------");
        for(int i = 0; i < grid.length; i++) {
            System.out.print(" " + i + "|");
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j]!= mine) {
                setBlock(i, j);
            }
            
            if(lost == true && grid[i][j] == mine) {
                System.out.print(grid[i][j] + " ");
            } else if(!revealed[i][j]) {
                System.out.print("? ");
            } else {
                System.out.print(grid[i][j] + " ");
            }
            }
            System.out.println();
        }
        
    }
    
    public static boolean reveal (int r, int c) {
        if(r < 0 || r >= rows || c < 0 || c >= cols) {
            return false;
        }
        
        if(revealed[r][c] == true) {
            return false;
        }
        
        revealed [r][c] = true;
        
        if(grid[r][c]!= 0) {
            return false;
        }
        
        for(int i = -1; i <= 1; i ++) {
            for(int j = -1; j <= 1 ; j++) {
                reveal(r + i, c + j);
            }
        }
        return true;
    }
    
    public static void setBlock(int r, int c) {
        int rows = grid.length;
        int cols = grid[0].length;
          int count = 0;
        for(int i = -1; i <= 1; i ++) {
            for(int j = -1; j <= 1; j++) {
                int a = r+i;
                int b = c+j;
                
                if(a >= 0 && a < rows && b >= 0 && b < cols) {
                    if(grid[a][b] == mine) {
                        count = count + 1;
                    }
                }
                
            }
            
        }
        
        grid[r][c] = count;
    }
    public static void placeMines() {
      
             
          int i = 0;
          
          while( i < 10) {
          int randomRow = (int)(Math.random()*rows);
          int randomCol = (int)(Math.random()*cols);
          
          if(grid[randomRow][randomCol] != mine) {
              grid[randomRow][randomCol] = mine;
              i ++;
          }
          
          
        }
        
        
}

}