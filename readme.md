## TP8 — Character Manager GUI & Analisis MVC

### 1. Screenshot MainWindow
![Screenshot MainWindow TP8](screenshots/mainwindow_tp8.png)

*Output menampilkan 5 karakter dengan statistik `Total Karakter: 5 | Rata-rata Level: 68.40`.*

### 2. Aliran Data & Konsep MVC
Aliran data dimulai dari `Main.java` yang menginisialisasi data 5 karakter, memasukkannya ke dalam `CharacterManager`, lalu mengirimkannya ke `MainWindow` melalui `SwingUtilities.invokeLater()`. Dalam arsitektur MVC, `CharacterManager` (beserta `Character`) berperan sebagai **Model** yang bertugas menyimpan dan mengelola data, sedangkan `MainWindow` berperan sebagai **View** yang murni fokus menampilkan daftar karakter serta statistik rata-rata level ke layar. Sementara itu, `Main` saat ini bertindak sebagai perantara awal yang menghubungkan keduanya (peran yang nantinya akan dipisahkan ke kelas **Controller** khusus seiring bertambahnya interaksi pengguna).

### 3. Daftar Karakter Baru
- **Sanji** (Tipe: Fighter, Level: 72) — Alasan: Ditambahkan untuk memperkuat lini serang tim dengan tipe *Fighter* kedua pada level tinggi.
- **Chopper** (Tipe: Support, Level: 55) — Alasan: Ditambahkan untuk melengkapi variasi peran di dalam tim sebagai karakter tipe *Support* dengan level menengah.

### 4. Analisis GUI & MVC (Bagian D)
[Link Google Docs Analisis GUI & MVC (Bagian D)](https://docs.google.com/document/d/1xOjn-u16UYpCpHiT57t2JGz1Uh-e2ywsoBqPbNVQDig/edit?usp=sharing)