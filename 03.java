
class MatrixAverage {

    public static void main(String[] args) {

        int[][] arr
                = {
                    {80, 70, 90},
                    {60, 80, 70},
                    {100, 90, 80}
                };

        int stu_sum;
        float stu_average;

        //student average
        for (int i = 0; i < arr.length; i++) {
            stu_sum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                stu_sum += arr[i][j];
            }

            stu_average = stu_sum / arr.length;
            System.out.println("Student " + (i + 1) + " Avg: " + stu_average);
        }

        //Subject Average
        float sub_avg;
        int sub_sum;

        for (int j = 0; j < arr[0].length; j++) {
            sub_sum = 0;
            for (int i = 0; i < arr.length; i++) {
                sub_sum += arr[i][j];
            }
            sub_avg = sub_sum / arr.length;
            System.out.println("SUbject " + (j + 1) + " Avg: " + sub_avg);
        }
    }
}
