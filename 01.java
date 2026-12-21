class Average {
    public static void main(String[] args) {
        int[] arr = {30, 40, 50, 60, 70, 80};

        int sum = 0;
        int peak = arr[0];
        int month = 1;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (arr[i] > peak) {
                peak = arr[i];
                month = i + 1;
            }
        }

        double avg = (double) sum / arr.length;

        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > avg) {
                count++;
            }
        }

        System.out.println("Total: " + sum);
        System.out.println("Average: " + avg);
        System.out.println("Peak: " + peak);
        System.out.println("Peak Month: " + month);
        System.out.println("Above Average Months: " + count);
    }
}