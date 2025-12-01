// MergeSortExample.java
public class MergeSort {
    // Fungsi utama untuk merge sort descending
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2; // Hitung titik tengah
            mergeSort(arr, left, mid); // Rekursi untuk bagian kiri
            mergeSort(arr, mid + 1, right); // Rekursi untuk bagian kanan
            merge(arr, left, mid, right); // Gabungkan kedua bagian
        }
    }

    // Fungsi merge untuk menggabungkan dua subarray dalam urutan descending
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1; // Ukuran subarray kiri
        int n2 = right - mid; // Ukuran subarray kanan

        // Array sementara untuk subarray kiri dan kanan
        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        // Salin data ke array sementara
        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        // Gabungkan array sementara kembali ke arr dalam urutan descending
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftArr[i] >= rightArr[j]) { // Ubah >= untuk descending (terbesar dulu)
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // Salin sisa elemen dari leftArr jika ada
        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        // Salin sisa elemen dari rightArr jika ada
        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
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

        mergeSort(arr, 0, arr.length - 1); // Panggil merge sort

        System.out.println("Array setelah sorting (descending):");
        printArray(arr);
    }
}