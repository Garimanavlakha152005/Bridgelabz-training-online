
class Rotate {

    public static void main(String[] args) {

        int[][] original_mat = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int n = original_mat.length;

        int[][] new_mat = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                new_mat[j][n - 1 - i] = original_mat[i][j];

            }
        }

        System.out.println("Rotated 90 Clockwise:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(new_mat[i][j] + " ");
            }
            System.out.println();
        }
    }
}
