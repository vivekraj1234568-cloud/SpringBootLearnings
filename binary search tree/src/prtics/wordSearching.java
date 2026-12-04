package prtics;

public class wordSearching {
     public static void main(String[] args){
          char [][]  arr ={{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
           String s= "SEE";
           exist(arr,s);
     }
    public static boolean exist(char[][] board, String word) {
        int m=board.length;
        int n= board[0].length;
        int s=word.length();
        for(int i=0; i<m; i++){
            for(int j=0;j<n;j++){
                for (int k=0;k<=s;k++){
                    char ch=word.charAt(k);
                    if(board[i][k]!=ch){
                        return false ;
                    }
                }

            }
        }
        return true;

    }
}
