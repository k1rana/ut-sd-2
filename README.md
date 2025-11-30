- Nama : Farhan Brillan Widyakirana

1. Buat program Java yang mengurutkan data dari terbesar ke terkecil menggunakan Merge Sort, Tentukan sendiri nilai untuk variabel (misal): a1, a2, a3, a4, a5, a6, a7, a8 (minimal 8 elemen). Kemudian buat analisa kinerja algoritma tersebut menurut anda?  (45 Poin)

O(n log n)
O(n^2)
```
Bagi:     [45,23,78,12,67,34,89,56]
          /                      \
    [45,23,78,12]            [67,34,89,56]
      /      \                  /      \
  [45,23]  [78,12]          [67,34]  [89,56]
   /  \      /  \            /  \      /  \
 [45][23] [78][12]        [67][34] [89][56]

Gabung:   [45][23] → [45,23]
          [78][12] → [78,12]
          Lalu gabung → [78,45,23,12]
          (dan seterusnya...)
```

2. Buat program Java yang mengurutkan data dari terbesar ke terkecil menggunakan Counting Sort, Tentukan sendiri nilai untuk variabel (misal): a1, a2, a3, a4, a5, a6, a7, a8 minimal 8 elemen). Kemudian buat analisa kinerja algoritma tersebut menurut anda? (40 Poin)

O(n+k)

1, 1_000_000