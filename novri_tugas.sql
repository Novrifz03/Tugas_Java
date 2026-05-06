-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: May 04, 2026 at 12:19 PM
-- Server version: 8.4.3
-- PHP Version: 8.3.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `novri_tugas`
--

-- --------------------------------------------------------

--
-- Table structure for table `data_anggota`
--

CREATE TABLE `data_anggota` (
  `Nis` int NOT NULL,
  `Nama` varchar(30) NOT NULL,
  `Jenis_Kelamin` varchar(15) NOT NULL,
  `Telepon` varchar(20) NOT NULL,
  `Kelas` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `data_anggota`
--

INSERT INTO `data_anggota` (`Nis`, `Nama`, `Jenis_Kelamin`, `Telepon`, `Kelas`) VALUES
(241011, 'Novri Faudzan P', 'Laki - laki', '0857889910', '04TPLE001'),
(241012, 'Prabowo', 'Laki - laki', '08123456789', '04TPLE002'),
(241013, 'Jokowi', 'Laki - laki', '085812345678', '04TPLE001'),
(241014, 'b', 'Perempuan', '0857663535', '04TPLE003'),
(241015, 'raihan', 'Laki - laki', '073163823782', '04TPLE005');

-- --------------------------------------------------------

--
-- Table structure for table `data_buku`
--

CREATE TABLE `data_buku` (
  `Kode_Buku` int NOT NULL,
  `Judul_Buku` varchar(30) NOT NULL,
  `Pengarang` varchar(30) NOT NULL,
  `Penerbit` varchar(30) NOT NULL,
  `Tahun_Terbit` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `data_buku`
--

INSERT INTO `data_buku` (`Kode_Buku`, `Judul_Buku`, `Pengarang`, `Penerbit`, `Tahun_Terbit`) VALUES
(1101, 'Cahaya Bulan', 'Andika Gunawan', 'Erlangga', '1994-04-08'),
(1102, 'Kisah 1000 Hamka', 'Hamka Kasyiron', 'Erlangga', '1992-08-05'),
(1103, 'Dilan 1990', 'Pidi Baiq', 'Pustaka Jaya', '2017-08-07');

-- --------------------------------------------------------

--
-- Table structure for table `data_peminjaman`
--

CREATE TABLE `data_peminjaman` (
  `Nim` int NOT NULL,
  `Nama` varchar(30) NOT NULL,
  `Kode_Buku` int NOT NULL,
  `Nama_Buku` varchar(30) NOT NULL,
  `Tanggal_Pinjam` date NOT NULL,
  `Tanggal_Kembali` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `data_peminjaman`
--

INSERT INTO `data_peminjaman` (`Nim`, `Nama`, `Kode_Buku`, `Nama_Buku`, `Tanggal_Pinjam`, `Tanggal_Kembali`) VALUES
(241011, 'Novri Faudzan', 1101, 'Cahaya Bulan', '2026-04-17', '2026-05-07'),
(241012, 'Rangga Pratama', 1102, 'Kisah 1000 Hamka', '2026-04-20', '2026-05-16');

-- --------------------------------------------------------

--
-- Table structure for table `tblogin`
--

CREATE TABLE `tblogin` (
  `Username` varchar(30) NOT NULL,
  `Password` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `tblogin`
--

INSERT INTO `tblogin` (`Username`, `Password`) VALUES
('babi', '54321'),
('novri', '123'),
('rangga', '123');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `data_anggota`
--
ALTER TABLE `data_anggota`
  ADD PRIMARY KEY (`Nis`);

--
-- Indexes for table `data_buku`
--
ALTER TABLE `data_buku`
  ADD PRIMARY KEY (`Kode_Buku`);

--
-- Indexes for table `data_peminjaman`
--
ALTER TABLE `data_peminjaman`
  ADD PRIMARY KEY (`Nim`);

--
-- Indexes for table `tblogin`
--
ALTER TABLE `tblogin`
  ADD PRIMARY KEY (`Username`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
