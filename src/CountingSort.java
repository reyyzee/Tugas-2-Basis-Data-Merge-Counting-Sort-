// CountingSortExample.java
public class CountingSort {
    // Fungsi counting sort untuk descending order
    public static void countingSort(int[] arr) {
        int n = arr.length;
        int max = arr[0]; // Cari nilai maksimum
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Array count untuk menghitung frekuensi (ukuran max+1)
        int[] count = new int[max + 1];
        for (int i = 0; i < n; i++) {
            count[arr[i]]++;
        }

        // Modifikasi count untuk descending: akumulasi dari belakang
        for (int i = max - 1; i >= 0; i--) {
            count[i] += count[i + 1];
        }

        // Array output untuk hasil sorting
        int[] output = new int[n];
        for (int i = 0; i < n; i++) {
            output[count[arr[i]] - 1] = arr[i]; // Tempatkan di posisi descending
            count[arr[i]]--;
        }

        // Salin output kembali ke arr
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    // Fungsi untuk mencetak array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 15, 30, 25, 35, 40}; // Array dengan 8 elemen
        System.out.println("Array sebelum sorting:");
        printArray(arr);

        countingSort(arr); // Panggil counting sort

        System.out.println("Array setelah sorting (descending):");
        printArray(arr);
    }
}