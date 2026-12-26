import java.util.Scanner;

class DisplayRackRotateLeft {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Array length: ");
        int n = scanner.nextInt();

        int[] shelf = new int[n];

        System.out.println("Enter elements of array: ");
        for (int i = 0; i < n; i++) {
            shelf[i] = scanner.nextInt();
        }

        System.out.println("Rotate left by: ");
        int k = scanner.nextInt();

        k = k % n;

        int temp;

        for (int j = 0; j < k; j++) {
            for (int i = 0; i < shelf.length-1; i++) {
                temp = shelf[i];
                shelf[i] = shelf[i + 1];
                shelf[i + 1] = temp;
            }
        }

        for(int i=0;i<shelf.length;i++){
            System.out.println(shelf[i]+" ");
        }
    }


}
