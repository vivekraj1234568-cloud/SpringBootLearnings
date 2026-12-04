package backtarcking;

public class nQueens {
    public static void main(String[] args) {
         int n=4;
          char[][] board= new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j]='.';

            }

        }
        nqueen(board,0);

    }
    public static void nqueen(char[][] board,int row){
        int n= board.length;
        if(row==n){// base case
            for (int i = 0; i <n ; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(board[i][j]);

                }
                System.out.println();
            }
            System.out.println();

            return;
        }
        for (int j = 0; j <n ; j++) { // row[0] work and call
            if(isSafe(board,row,j)){
                board[row][j]='Q';
                nqueen(board,row+1);
                board[row][j]='.';// backtracking

            }

        }
    }
    public static boolean isSafe(char[][] board,int row, int col){
         int n= board.length;
         // row check karo
        for (int j = 0; j < n; j++) {
             if( board[row][j]=='Q') return false;
        }
         // coloum check karo
        for (int i = 0; i < n; i++) {
            if(board[i][col]=='Q') return false;

        }
        // chech north_east
        int i=row;
         int j= col;
          while(i>=0 && j<n){
              if(board[i][j]=='Q') return false;
              i--;
              j++;
          }
        // chech  sount_east
        i=row;
        j= col;
        while(i<n && j<n){
            if(board[i][j]=='Q') return false;
            i++;
            j++;
        }
        // chech  south_wast
         i=row;
        j= col;
        while(i<n && j>=0){
            if(board[i][j]=='Q') return false;
            i++;j--;
        }
        // chech north_wast
         i=row;
         j= col;
        while(i>=0 && j>=0){
            if(board[i][j]=='Q') return false;
            i--;j-- ;
        }
return true;
    }
}