# JavaFX Point of Sale (POS) System

## Description
A simple desktop Point of Sale (POS) application designed using **JavaFX** for the Graphical User Interface (GUI) and **MySQL** for database management. This application provides an authentication system, product selection management, and an interactive cashier mode to calculate total transaction prices.

## Key Features
* **Login System:** Restricts access using username and password verification directly connected to the database.
* **Product Management:** Users can select and add products to the checkout list. Product data is automatically loaded from a local `products.csv` file.
* **Cashier Mode:** A dedicated interface to review order summaries and calculate total transaction prices in real-time.
* **Responsive UI Design:** The interface is neatly organized using `VBox`, `GridPane`, and customized visually via `styles.css`.

## Technologies Used
* **Programming Language:** Java
* **GUI Framework:** JavaFX
* **Database:** MySQL
* **Connector:** MySQL Connector/J

## Prerequisites
Ensure the following environments are installed on your computer:
* Java Development Kit (JDK)
* JavaFX SDK (This project uses version 21.0.1)
* MySQL Server (e.g., XAMPP)
* `mysql-connector-j-8.2.0.jar`

## Installation and Usage Guide

### 1. Database Setup
1. Open your MySQL server (e.g., via XAMPP and access phpMyAdmin).
2. Create a new database named `posdb`.
3. Import the provided `posdb.sql` file into the `posdb` database to generate the `users` table structure and insert the default admin account (Username: `admin`, Password: `admin`).

### 2. Product Data Preparation
Ensure the `products.csv` file is located in the root directory of the application. The system requires this file to load the available items and their prices upon startup.

### 3. Compile the Code
Open your terminal or command prompt and run the following compilation command. *(Note: Adjust the file paths for the JavaFX SDK and MySQL Connector to match the directories on your local machine).*
Example:
```bash
javac --module-path "E:\Aplikasi Point Of Sale\lib\JavaFX\javafx-sdk-21.0.1\lib" --add-modules javafx.controls,javafx.fxml -cp "E:\Aplikasi Point Of Sale\lib\mysql-connector-j-8.2.0.jar;." MainApp.java
```


## 👤Author

**Kevin Leonardo Tanata**
* Creator & Developer

=====================================================

# JavaFX Point of Sale (POS) System

## Deskripsi
Aplikasi desktop Point of Sale (POS) sederhana yang dirancang menggunakan **JavaFX** untuk antarmuka pengguna (GUI) dan **MySQL** untuk manajemen basis data. Aplikasi ini menyediakan sistem otentikasi, manajemen pemilihan produk, serta mode kasir interaktif untuk menghitung total transaksi.

## Fitur Utama
* **Sistem Login:** Membatasi akses menggunakan verifikasi username dan password langsung dari database.
* **Manajemen Produk:** Pengguna dapat menambahkan produk ke dalam daftar belanja. Data produk otomatis dimuat dari file `products.csv`.
* **Mode Kasir:** Antarmuka khusus untuk menampilkan ringkasan pesanan dan mengkalkulasi total harga transaksi secara real-time.
* **Desain UI Responsif:** Antarmuka ditata rapi menggunakan `VBox`, `GridPane`, dan kustomisasi visual melalui `styles.css`.

## Teknologi yang Digunakan
* **Bahasa Pemrograman:** Java
* **GUI Framework:** JavaFX
* **Database:** MySQL
* **Konektor:** MySQL Connector/J

## Persyaratan Sistem (Prerequisites)
Pastikan environment berikut sudah terinstal di komputermu:
* Java Development Kit (JDK)
* JavaFX SDK (Contoh ini menggunakan versi 21.0.1)
* MySQL Server (bisa menggunakan XAMPP)
* `mysql-connector-j-8.2.0.jar`

## Panduan Instalasi dan Penggunaan

### 1. Setup Database
1. Buka MySQL server kamu (misalnya melalui XAMPP dan akses phpMyAdmin).
2. Buat database baru dengan nama `posdb`.
3. Lakukan *import* file `posdb.sql` ke dalam database `posdb` untuk membuat struktur tabel `users` dan memasukkan data akun *default* (Username: `admin`, Password: `admin`).

### 2. Persiapan Data Produk
Pastikan file `products.csv` berada di direktori utama aplikasi agar sistem bisa memuat daftar harga dan barang saat aplikasi pertama kali dijalankan.

### 3. Kompilasi (Compile) Code
Buka terminal atau command prompt, lalu jalankan perintah kompilasi berikut. *(Catatan: Sesuaikan path menuju JavaFX SDK dan MySQL Connector sesuai dengan direktori di komputermu).*

contoh:
```bash
javac --module-path "E:\Aplikasi Point Of Sale\lib\JavaFX\javafx-sdk-21.0.1\lib" --add-modules javafx.controls,javafx.fxml -cp "E:\Aplikasi Point Of Sale\lib\mysql-connector-j-8.2.0.jar;." MainApp.java
```

## 👤Pembuat

**Kevin Leonardo Tanata**
* Creator & Developer
