
class Saddle_Point{

    public static void main(String[] args){
        int[][] arr={
            {3,7,8},
            {9,11,13},
            {15,16,17}
        };

        int row=0;
        int min=0;

        int max = 0;

        while(row<arr.length) {
            int min_col=0;
            min = arr[row][0];
            for (int i = 0; i < arr[0].length; i++) {

                if (arr[row][i] < min) {
                    min = arr[row][i];
                    min_col = i;
                }
            }


            max = arr[0][min_col];
            for (int i = 0; i < arr.length; i++) {

                if (arr[i][min_col] > max) {
                    max = arr[i][min_col];
                }
            }


            if (min == max) {
                System.out.println("Saddle Point: " + min + " at (Row " + (row + 1) + ", Col " + (min_col + 1) + ")");
                return;
            }
            row++;
        }
        System.out.println("no saddle point");
    }
}