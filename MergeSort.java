public class MergeSort {
    public static void main(String[] args) {
        // Data array dengan 8 elemen
        int[] arr = {45, 23, 78, 12, 67, 34, 89, 56};
        
        System.out.println("Data Sebelum Diurutkan:");
        printArray(arr);
        
        // Mulai menghitung waktu eksekusi
        long startTime = System.nanoTime();
        
        // Memanggil Merge Sort
        mergeSort(arr, 0, arr.length - 1);
        
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        
        System.out.println("\nData Setelah Diurutkan (Terbesar ke Terkecil):");
        printArray(arr);
        
        System.out.println("\nWaktu Eksekusi: " + duration + " nanodetik");
        System.out.println("Waktu Eksekusi: " + (duration / 1000000.0) + " milidetik");
    }
    
    // Fungsi Merge Sort
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            // Mencari titik tengah
            int mid = left + (right - left) / 2;
            
            // Sort bagian kiri
            mergeSort(arr, left, mid);
            
            // Sort bagian kanan
            mergeSort(arr, mid + 1, right);
            
            // Merge kedua bagian
            merge(arr, left, mid, right);
        }
    }
    
    // Fungsi Merge (untuk mengurutkan dari besar ke kecil)
    public static void merge(int[] arr, int left, int mid, int right) {
        // Ukuran subarray
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        // Array temporary
        int[] L = new int[n1];
        int[] R = new int[n2];
        
        // Copy data ke array temporary
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }
        
        // Merge array temporary kembali ke arr[]
        int i = 0, j = 0;
        int k = left;
        
        // Bandingkan dan merge (terbesar ke terkecil)
        while (i < n1 && j < n2) {
            if (L[i] >= R[j]) {  // >= untuk descending order
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }
        
        // Copy sisa elemen L[] jika ada
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        
        // Copy sisa elemen R[] jika ada
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
    
    // Fungsi untuk mencetak array
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

}