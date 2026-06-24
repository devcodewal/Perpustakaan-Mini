# Perpustakaan Mini

Aplikasi web CRUD berbasis Java Spring Boot untuk mengelola buku, data peminjam, serta transaksi peminjaman dan pengembalian.

## Fitur

- CRUD dan pencarian data buku
- CRUD dan pencarian data peminjam
- Pencatatan transaksi peminjaman
- Pengembalian buku dan pembaruan stok otomatis
- Penanda pinjaman terlambat
- Validasi input serta perlindungan riwayat transaksi
- Dashboard ringkasan
- Database MySQL 8

## Menjalankan aplikasi

Prasyarat: Java 17+ dan MySQL 8. Maven tidak perlu dipasang karena proyek menyediakan Maven Wrapper.

Buat database terlebih dahulu:

```sql
CREATE DATABASE perpustakaan_mini
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

Konfigurasi default menggunakan `root` tanpa password di `localhost:3306`, sesuai konfigurasi umum Laragon. Jika berbeda, atur environment variable sebelum menjalankan:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="password_mysql"
$env:DB_URL="jdbc:mysql://localhost:3306/perpustakaan_mini?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Bangkok"
```

```powershell
.\mvnw.cmd spring-boot:run
```

Buka http://localhost:8080 di browser.

Untuk membuat berkas JAR:

```powershell
.\mvnw.cmd clean package
java -jar target/perpustakaan-mini-0.0.1-SNAPSHOT.jar
```
