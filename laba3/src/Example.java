public class Example {
    public static void main(String[] args){
        int size = Integer.parseInt(args[0]);
        int[][] ans = matrix(size);
        for(int i = 0; i < size; i++) {
            for(int j = 0; j < i + 1; j++)
                System.out.printf("%d ", ans[i][j]);
            System.out.println();
        }
    }
    public static int[][] matrix(int n) {
        int[][] ans = new int[n][];
        for(int i = 0; i < n; i++){
            ans[i] = new int[i + 1];
            ans[i][0] = 1;
            ans[i][i] = 1;
            for(int j = 1; j < i; j++){
                ans[i][j] = ans[i - 1][j - 1] + ans[i - 1][j];
            }
        }
        return ans;
    }
}
