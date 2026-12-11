## Soal 1 — Tebak Output (`try`, `catch`, `finally`)
### Jawaban & Analisis
* **Output Lengkap di Console:**
  ```text
  A
  C
  D
  E
  ```

* **Apakah baris `"B"` ikut tercetak?**  
  **Tidak**, baris `"B"` tidak ikut tercetak.

* **Penjelasan Alur Eksekusi:**
  1. Program mengeksekusi baris pertama di dalam blok `try` dan mencetak **`A`**.
  2. Pada baris berikutnya (`System.out.println(angka[3]);`), program mencoba mengakses elemen indeks ke-3 dari array `angka`. Karena array tersebut hanya memiliki 3 elemen (indeks valid: `0`, `1`, dan `2`), Java melemparkan **`ArrayIndexOutOfBoundsException`**.
  3. Begitu *exception* terjadi, sisa baris di dalam blok `try` langsung dilewati/dihentikan, sehingga `System.out.println("B");` **tidak pernah dieksekusi**.
  4. Kontrol program melompat ke blok `catch (ArrayIndexOutOfBoundsException e)` yang sesuai, lalu mencetak **`C`**.
  5. Blok `finally` selalu dijalankan dalam kondisi apa pun (baik terjadi error maupun tidak), sehingga mencetak **`D`**.
  6. Setelah blok `try-catch-finally` selesai, program melanjutkan eksekusi baris terakhir di luar blok dan mencetak **`E`**.

---

## Soal 2 — Identifikasi Jenis Exception

### Jawaban & Analisis
1. `int hasil = 15 / 0;`
   * **Jenis Exception:** `ArithmeticException`
   * **Penyebab:** Terjadi operasi aritmetika ilegal pada bilangan bulat (`int`), yaitu pembagian dengan angka nol (`0`).

2. `String nama = null; System.out.println(nama.length());`
   * **Jenis Exception:** `NullPointerException`
   * **Penyebab:** Program berusaha memanggil method instance (`.length()`) pada variabel referensi objek `nama` yang bernilai `null` (tidak merujuk ke objek apa pun di memori).

3. `int nilai = Integer.parseInt("sepuluh");`
   * **Jenis Exception:** `NumberFormatException`
   * **Penyebab:** Method `Integer.parseInt()` gagal mengonversi string `"sepuluh"` menjadi tipe numerik `int` karena karakter di dalamnya bukan format angka yang valid.

4. `int[] data = {1, 2}; System.out.println(data[5]);`
   * **Jenis Exception:** `ArrayIndexOutOfBoundsException`
   * **Penyebab:** Program mencoba mengakses indeks ke-5 pada array `data` yang hanya memiliki panjang 2 elemen (indeks valid hanya `0` dan `1`).

---

## Soal 3 — Cari dan Perbaiki Bug (*Debugging*)

### Identifikasi 2 Kesalahan & Penyebabnya
1. **Urutan Blok `catch` Terbalik (*Unreachable Catch Block*):**
   * **Masalah:** `catch (Exception e)` diletakkan sebelum `catch (InputMismatchException e)`.
   * **Penyebab:** Dalam hierarki pewarisan Java, `Exception` adalah *superclass* (induk) dari `InputMismatchException`. Jika `Exception` diletakkan di atas, semua error akan langsung tertangkap di blok pertama. Akibatnya, blok `catch (InputMismatchException e)` di bawahnya tidak akan pernah tercapai (*unreachable code*) dan menimbulkan *compile-time error*.
   * **Solusi:** Letakkan *subclass* (`InputMismatchException`) terlebih dahulu, baru diikuti *superclass* (`Exception`) di bagian paling bawah.

2. **Infinite Loop Akibat Buffer `Scanner` Tidak Dibersihkan:**
   * **Masalah:** Program mencetak pesan error terus-menerus tanpa henti ketika pengguna memasukkan input selain angka.
   * **Penyebab:** Saat `sc.nextInt()` gagal membaca input (misalnya pengguna mengetik `"abc"`), ia langsung melemparkan `InputMismatchException` **tanpa menghapus** token `"abc"` dari buffer `Scanner`. Pada perulangan `while` berikutnya, `sc.nextInt()` kembali membaca `"abc"` yang masih tertinggal di buffer, sehingga terjadi error berulang tanpa henti.
   * **Solusi:** Tambahkan `sc.nextLine();` di dalam blok `catch` untuk membuang sisa input yang tidak valid dari buffer `Scanner`.

---

## Soal 4 — Penggunaan `throw` dan `throws`

### Deskripsi Tugas
Membuat method `tarikSaldo(int saldo, int jumlah)` yang mendeklarasikan `throws Exception` untuk memvalidasi jumlah penarikan saldo, lalu memanggilnya di dalam `main()` menggunakan blok `try-catch` dan menampilkan pesan error melalui `e.getMessage()`.

### Penjelasan Konsep & Output
* **`throws Exception`:** Diletakkan pada *method signature* untuk memberitahu pemanggil method (`main()`) bahwa method ini berpotensi melemparkan *checked exception* sehingga wajib ditangani dengan blok `try-catch`.
* **`throw new Exception(...)`:** Digunakan di dalam tubuh method untuk membangkitkan objek exception secara eksplisit ketika aturan bisnis dilanggar (`jumlah <= 0` atau `jumlah > saldo`).
* **Output saat dijalankan:**
  ```text
  Error: Saldo tidak mencukupi
  ```

---

## Soal 5 — Praktik Ngoding (*Multi-catch* + *Loop* + `finally`)

### Deskripsi Tugas
Membuat program pembagian dua bilangan bulat (`a / b`) menggunakan `Scanner` yang menangani `InputMismatchException` dan `ArithmeticException`, mengulang permintaan input via `while (true)` sampai berhasil, serta mencetak pesan pengecekan di blok `finally` pada setiap percobaan.

