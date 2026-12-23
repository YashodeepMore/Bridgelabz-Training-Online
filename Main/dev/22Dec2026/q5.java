class Main {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50, 60};
        int n = 6, k = 2;

        k = k % n;

        for(int i = k; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        for(int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}