class Temperature {
    public static void main(String[] args) {
        int[] arr = {4, -15, 6, 9, 7, 11};

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < -10) {
                System.out.println("Skipped Glitch : " + arr[i] + " C");
                continue;
            }

            if (arr[i] > 8) {
                System.out.println("Danger Spike Halted at Reading #" + (i + 1) + " (" + arr[i] + " C)");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("All Safe");
        }
    }
}