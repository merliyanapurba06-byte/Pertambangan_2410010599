-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 05, 2026 at 11:17 AM
-- Server version: 5.7.39
-- PHP Version: 8.3.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pertambangann_2410010599`
--

-- --------------------------------------------------------

--
-- Table structure for table `alat_berat`
--

CREATE TABLE `alat_berat` (
  `kd_alat` int(11) NOT NULL,
  `Alat` varchar(30) DEFAULT NULL,
  `Qty` int(11) DEFAULT NULL,
  `Keterangan` text,
  `g_alat` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `alat_berat`
--

INSERT INTO `alat_berat` (`kd_alat`, `Alat`, `Qty`, `Keterangan`, `g_alat`) VALUES
(7, 'Wheel Loader WA200', 2, 'Kondisi baik baru servis', 'G003'),
(9, ' Grader GD511', 3, 'Kondisi baik', 'G005'),
(10, 'Vibro Roller BW211', 4, 'Kondisi baik dan terawat', 'G006');

-- --------------------------------------------------------

--
-- Table structure for table `bayar`
--

CREATE TABLE `bayar` (
  `id_bayar` int(11) NOT NULL,
  `id_tagihan` varchar(28) DEFAULT NULL,
  `Total` int(11) DEFAULT NULL,
  `Bayar` int(11) DEFAULT NULL,
  `Sisa` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `bayar`
--

INSERT INTO `bayar` (`id_bayar`, `id_tagihan`, `Total`, `Bayar`, `Sisa`) VALUES
(1, 'TGH-001', 15000000, 15000000, 2),
(2, 'TGH-002', 12500000, 5000000, 7500000);

-- --------------------------------------------------------

--
-- Table structure for table `biaya_sewa`
--

CREATE TABLE `biaya_sewa` (
  `id_biaya` int(11) NOT NULL,
  `Biaya` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `biaya_sewa`
--

INSERT INTO `biaya_sewa` (`id_biaya`, `Biaya`) VALUES
(1, 1500000),
(2, 2500000);

-- --------------------------------------------------------

--
-- Table structure for table `klien`
--

CREATE TABLE `klien` (
  `kd_klien` int(11) NOT NULL,
  `Nama` varchar(30) DEFAULT NULL,
  `Alamat` text,
  `Email` varchar(35) DEFAULT NULL,
  `Npwp` varchar(20) DEFAULT NULL,
  `no_telp` varchar(13) DEFAULT NULL,
  `no_fax` varchar(10) DEFAULT NULL,
  `Username` varchar(10) DEFAULT NULL,
  `Password` varchar(10) DEFAULT NULL,
  `Status` varchar(1) DEFAULT NULL,
  `G_NPWP` varchar(50) DEFAULT NULL,
  `G_TDP` varchar(50) DEFAULT NULL,
  `G_SITU` varchar(50) DEFAULT NULL,
  `G_SIUP` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `klien`
--

INSERT INTO `klien` (`kd_klien`, `Nama`, `Alamat`, `Email`, `Npwp`, `no_telp`, `no_fax`, `Username`, `Password`, `Status`, `G_NPWP`, `G_TDP`, `G_SITU`, `G_SIUP`) VALUES
(1, 'PT Borneo Coal', 'Jl. A. Yani Km 5, Banjarmasin', 'borneo@mail.com', '01.234.567.8-901', '08927685674', '0511123457', 'borneo', '12345', '2', 'NPWP-001', 'TDP-001', 'SITU-001', 'SIUP-001'),
(2, 'PT Borneo Tambang Jaya', 'Jl. A. Yani Km. 5, Banjarmasin', 'admin@borneotambang.co.id', '01.234.567.8-731.000', '081251001122', '0511325111', 'borneo01', 'pass123', '1', 'npwp_borneo.jpg', 'tdp_borneo.jpg', 'situ_borneo.jpg', 'siup_borneo.jpg'),
(3, 'CV Karya Konstruksi', 'Jl. Gatot Subroto No. 12, Banjarmasin', 'info@karyakonstruksi.com', '02.345.678.9-731.000', '081348223344', '0511326222', 'karya02', 'pass456', '5', 'npwp_karya.jpg', 'tdp_karya.jpg', 'situ_karya.jpg', 'siup_karya.jpg'),
(4, 'PT Kalimantan Alatindo', 'Jl. Brigjen H. Hasan Basri, Banjarmasin', 'kontak@kalalatindo.co.id', '03.456.789.0-731.000', '082153445566', '0511330333', 'kalim03', 'pass789', '1', 'npwp_kalim.jpg', 'tdp_kalim.jpg', 'situ_kalim.jpg', 'siup_kalim.jpg');

-- --------------------------------------------------------

--
-- Table structure for table `sewa`
--

CREATE TABLE `sewa` (
  `kd_sewa` varchar(5) NOT NULL,
  `tgl_sewa` date DEFAULT NULL,
  `kd_klien` int(11) DEFAULT NULL,
  `kd_alat` int(11) DEFAULT NULL,
  `Lama` int(11) DEFAULT NULL,
  `status_sewa` int(11) DEFAULT NULL,
  `id_biaya` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `sewa`
--

INSERT INTO `sewa` (`kd_sewa`, `tgl_sewa`, `kd_klien`, `kd_alat`, `Lama`, `status_sewa`, `id_biaya`) VALUES
('SW002', '2026-12-02', 2, 7, 7, 2, 2);

-- --------------------------------------------------------

--
-- Table structure for table `tagihan`
--

CREATE TABLE `tagihan` (
  `id_tagihan` varchar(28) NOT NULL,
  `no_faktur` varchar(20) DEFAULT NULL,
  `Items` text,
  `Tonage` double(5,3) DEFAULT NULL,
  `Cost` int(11) DEFAULT NULL,
  `kd_klien` int(11) DEFAULT NULL,
  `status_tagihan` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `tagihan`
--

INSERT INTO `tagihan` (`id_tagihan`, `no_faktur`, `Items`, `Tonage`, `Cost`, `kd_klien`, `status_tagihan`) VALUES
('TGH-001', 'INV-2026-001', 'Sewa Excavator PC200 + Mobilisasi', 20.500, 15000000, 1, 2),
('TGH-002', 'INV-2026-002', 'Sewa Bulldozer D65', 18.250, 12500000, 2, 0),
('TGH-004', 'INV-2026-004', 'Sewa Wheel Loader WA200', 12.750, 9500000, 4, 0);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `alat_berat`
--
ALTER TABLE `alat_berat`
  ADD PRIMARY KEY (`kd_alat`);

--
-- Indexes for table `bayar`
--
ALTER TABLE `bayar`
  ADD PRIMARY KEY (`id_bayar`),
  ADD KEY `fk_bayar_tagihan` (`id_tagihan`);

--
-- Indexes for table `biaya_sewa`
--
ALTER TABLE `biaya_sewa`
  ADD PRIMARY KEY (`id_biaya`);

--
-- Indexes for table `klien`
--
ALTER TABLE `klien`
  ADD PRIMARY KEY (`kd_klien`);

--
-- Indexes for table `sewa`
--
ALTER TABLE `sewa`
  ADD PRIMARY KEY (`kd_sewa`),
  ADD KEY `fk_sewa_klien` (`kd_klien`),
  ADD KEY `fk_sewa_alat` (`kd_alat`),
  ADD KEY `fk_sewa_biaya` (`id_biaya`);

--
-- Indexes for table `tagihan`
--
ALTER TABLE `tagihan`
  ADD PRIMARY KEY (`id_tagihan`),
  ADD KEY `fk_tagihan_klien` (`kd_klien`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `alat_berat`
--
ALTER TABLE `alat_berat`
  MODIFY `kd_alat` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `bayar`
--
ALTER TABLE `bayar`
  MODIFY `id_bayar` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `biaya_sewa`
--
ALTER TABLE `biaya_sewa`
  MODIFY `id_biaya` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `klien`
--
ALTER TABLE `klien`
  MODIFY `kd_klien` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `bayar`
--
ALTER TABLE `bayar`
  ADD CONSTRAINT `fk_bayar_tagihan` FOREIGN KEY (`id_tagihan`) REFERENCES `tagihan` (`id_tagihan`) ON DELETE CASCADE;

--
-- Constraints for table `sewa`
--
ALTER TABLE `sewa`
  ADD CONSTRAINT `fk_sewa_alat` FOREIGN KEY (`kd_alat`) REFERENCES `alat_berat` (`kd_alat`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_sewa_biaya` FOREIGN KEY (`id_biaya`) REFERENCES `biaya_sewa` (`id_biaya`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_sewa_klien` FOREIGN KEY (`kd_klien`) REFERENCES `klien` (`kd_klien`);

--
-- Constraints for table `tagihan`
--
ALTER TABLE `tagihan`
  ADD CONSTRAINT `fk_tagihan_klien` FOREIGN KEY (`kd_klien`) REFERENCES `klien` (`kd_klien`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
