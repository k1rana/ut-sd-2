public class CountingSort {
    public static void main(String[] args) {
        // Data array dengan 8 elemen (nilai positif untuk Counting Sort)
        int[] arr = {15, 8, 23, 4, 19, 12, 27, 11};
        
        System.out.println("Data Sebelum Diurutkan:");
        printArray(arr);
        
        // Mulai menghitung waktu eksekusi
        long startTime = System.nanoTime();
        
        // Memanggil Counting Sort (descending)
        countingSortDescending(arr);
        
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        
        System.out.println("\nData Setelah Diurutkan (Terbesar ke Terkecil):");
        printArray(arr);
        
        System.out.println("\nWaktu Eksekusi: " + duration + " nanodetik");
        System.out.println("Waktu Eksekusi: " + (duration / 1000000.0) + " milidetik");
    }
    
    // Fungsi Counting Sort untuk urutan descending (terbesar ke terkecil)
    public static void countingSortDescending(int[] arr) {
        int n = arr.length;
        
        // Mencari nilai minimum dan maksimum
        int max = arr[0];
        int min = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        
        int range = max - min + 1;
        
        // Array untuk menghitung frekuensi
        int[] count = new int[range];
        int[] output = new int[n];
        
        // Menghitung frekuensi setiap elemen
        for (int i = 0; i < n; i++) {
            count[arr[i] - min]++;
        }
        
        System.out.println("\nProses Counting Sort:");
        System.out.println("Range nilai: " + min + " - " + max);
        System.out.println("Ukuran count array: " + range);
        
        // Menampilkan frekuensi
        System.out.print("Frekuensi: ");
        for (int i = 0; i < range; i++) {
            if (count[i] > 0) {
                System.out.print((i + min) + "=" + count[i] + " ");
            }
        }
        System.out.println();
        
        // Mengubah count[i] menjadi posisi kumulatif (dari belakang untuk descending)
        for (int i = range - 2; i >= 0; i--) {
            count[i] += count[i + 1];
        }
        
        // Membangun output array (dari belakang untuk stable sort)
        for (int i = n - 1; i >= 0; i--) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
        }
        
        // Copy output array ke array asli
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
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
