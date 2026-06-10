-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3307
-- Generation Time: May 18, 2026 at 12:24 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `trainingmanagmentsystem2`
--

-- --------------------------------------------------------

--
-- Table structure for table `client`
--

CREATE TABLE `client` (
  `CLIENTID` int(11) NOT NULL,
  `FIRSTNAME` varchar(100) DEFAULT NULL,
  `LASTNAME` varchar(100) DEFAULT NULL,
  `EMAIL` varchar(100) DEFAULT NULL,
  `PHONE` varchar(20) NOT NULL,
  `GOAL` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `client`
--

INSERT INTO `client` (`CLIENTID`, `FIRSTNAME`, `LASTNAME`, `EMAIL`, `PHONE`, `GOAL`) VALUES
(2, 'Nikola', 'Nikolić', 'nikola.n@gmail.com', '064111222', 'Gubitak kilograma'),
(3, 'Milica', 'Simić', 'milica.s@yahoo.com', '065333444', 'Definicija mišića'),
(4, 'Marko', 'Kraljević', 'marko.k@gmail.com', '063999888', 'Povećanje snage'),
(5, 'Ana', 'Ivanović', 'ana.i@yahoo.com', '062123456', 'Kondicija'),
(6, 'Stefan', 'Nemanja', 'stefan.n@gmail.com', '069888777', 'Masa'),
(7, 'Jelena', 'Janković', 'jeca.j@gmail.com', '064444555', 'Fleksibilnost'),
(8, 'Igor', 'Vuković', 'igor.v@gmail.com', '060777333', 'Powerlifting'),
(9, 'Sara', 'Jovanović', 'sara.j@test.com', '061222333', 'Zatezanje'),
(10, 'Dragan', 'Stojković', 'piksi@fs.rs', '064555666', 'Kardio zdravlje'),
(11, 'Novak', 'Đoković', 'nole@tennis.com', '063111000', 'Izdržljivost'),
(12, 'Marija', 'Šerifović', 'mara@music.rs', '065888999', 'Mršavljenje'),
(13, 'Luka', 'Dončić', 'luka.d@nba.com', '066000777', 'Eksplozivnost'),
(14, 'Nikola', 'Jokić', 'joker@sombor.com', '062999111', 'Oporavak i snaga'),
(15, 'Mila', 'Milic', 'mila6767.m@gmail.com', '065 777 888', 'Mrsavljenje'),
(16, 'Petar', 'Petrovic', 'petar.@gmail.com', '065 77 858', 'Mrsavljenje'),
(17, 'Jana', 'Ristić', 'jana.ristic.2@gmail.com', '06578412', 'Definicija mišića');

-- --------------------------------------------------------

--
-- Table structure for table `progress`
--

CREATE TABLE `progress` (
  `PROGRESSID` int(11) NOT NULL,
  `CLIENTID` int(11) NOT NULL,
  `DATE` date NOT NULL,
  `WEIGHT` varchar(20) DEFAULT NULL,
  `BODYFATPERCENTAGE` varchar(20) DEFAULT NULL,
  `NOTE` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `progress`
--

INSERT INTO `progress` (`PROGRESSID`, `CLIENTID`, `DATE`, `WEIGHT`, `BODYFATPERCENTAGE`, `NOTE`) VALUES
(1, 2, '2026-05-14', '140', '40%', '');

-- --------------------------------------------------------

--
-- Table structure for table `schedule`
--

CREATE TABLE `schedule` (
  `SCHEDULEID` int(11) NOT NULL,
  `TRAININGID` int(11) DEFAULT NULL,
  `DATE` date NOT NULL,
  `TIME` time NOT NULL,
  `STATUS` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `trainer`
--

CREATE TABLE `trainer` (
  `TRAINERID` int(11) NOT NULL,
  `SPECIALIZATION` varchar(50) DEFAULT NULL,
  `EXPERIENCEYEARS` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `trainer`
--

INSERT INTO `trainer` (`TRAINERID`, `SPECIALIZATION`, `EXPERIENCEYEARS`) VALUES
(1, NULL, NULL),
(2, 'Yoga', 3);

-- --------------------------------------------------------

--
-- Table structure for table `training`
--

CREATE TABLE `training` (
  `TRAININGID` int(11) NOT NULL,
  `CLIENTID` int(11) DEFAULT NULL,
  `SCHEDULEID` int(11) DEFAULT NULL,
  `TRAINERID` int(11) DEFAULT NULL,
  `DATE` date NOT NULL,
  `DURATION` int(11) NOT NULL,
  `INTENSITY` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `training`
--

INSERT INTO `training` (`TRAININGID`, `CLIENTID`, `SCHEDULEID`, `TRAINERID`, `DATE`, `DURATION`, `INTENSITY`) VALUES
(2, 2, NULL, 2, '2026-05-14', 60, 'Medium');

-- --------------------------------------------------------

--
-- Table structure for table `training_plan`
--

CREATE TABLE `training_plan` (
  `PLANID` int(11) NOT NULL,
  `TRAINERID` int(11) NOT NULL,
  `CLIENTID` int(11) DEFAULT NULL,
  `DESCRIPION` text NOT NULL,
  `GOALS` text NOT NULL,
  `NAME` varchar(20) NOT NULL,
  `CREATEDDATE` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `training_plan`
--

INSERT INTO `training_plan` (`PLANID`, `TRAINERID`, `CLIENTID`, `DESCRIPION`, `GOALS`, `NAME`, `CREATEDDATE`) VALUES
(1, 2, 2, 'Ishrana, jak kardio , disciplina', 'Gubitak kilograma', 'Nikola', '2026-05-14');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `USERID` int(11) NOT NULL,
  `USERNAME` varchar(50) NOT NULL,
  `PASSWORD` varchar(50) NOT NULL,
  `ROLE` varchar(20) NOT NULL,
  `FIRSTNAME` varchar(50) NOT NULL,
  `LASTNAME` varchar(50) NOT NULL,
  `EMAIL` varchar(100) NOT NULL,
  `PHONE` varchar(20) DEFAULT NULL,
  `GOAL` varchar(100) DEFAULT NULL,
  `SPECIALIZATION` varchar(50) DEFAULT NULL,
  `EXPERIENCEYEARS` int(11) DEFAULT NULL,
  `TRAINERID` int(11) DEFAULT NULL,
  `CLIENTID` int(11) DEFAULT NULL,
  `CREATEDAT` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`USERID`, `USERNAME`, `PASSWORD`, `ROLE`, `FIRSTNAME`, `LASTNAME`, `EMAIL`, `PHONE`, `GOAL`, `SPECIALIZATION`, `EXPERIENCEYEARS`, `TRAINERID`, `CLIENTID`, `CREATEDAT`) VALUES
(1, 'admin', '1234', 'admin', 'Admin', 'Admin', 'admin@admin.com', NULL, NULL, NULL, NULL, NULL, NULL, NULL),
(2, 'trener1', 'sifra123', 'user', 'Trener', 'Jedan', 'trener@gym.com', NULL, NULL, NULL, NULL, NULL, NULL, NULL),
(3, 'marko', 'marko123', 'user', 'Marko', 'Markovic', 'marko@gmal.com', NULL, NULL, NULL, NULL, NULL, NULL, NULL);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `client`
--
ALTER TABLE `client`
  ADD PRIMARY KEY (`CLIENTID`);

--
-- Indexes for table `progress`
--
ALTER TABLE `progress`
  ADD PRIMARY KEY (`PROGRESSID`),
  ADD KEY `FK_BELEZINAPREDAK` (`CLIENTID`);

--
-- Indexes for table `schedule`
--
ALTER TABLE `schedule`
  ADD PRIMARY KEY (`SCHEDULEID`),
  ADD KEY `FK_ZAKAZAN2` (`TRAININGID`);

--
-- Indexes for table `trainer`
--
ALTER TABLE `trainer`
  ADD PRIMARY KEY (`TRAINERID`);

--
-- Indexes for table `training`
--
ALTER TABLE `training`
  ADD PRIMARY KEY (`TRAININGID`),
  ADD KEY `FK_PRISUSTVUJE` (`CLIENTID`),
  ADD KEY `FK_VODITRENING` (`TRAINERID`),
  ADD KEY `FK_ZAKAZAN` (`SCHEDULEID`);

--
-- Indexes for table `training_plan`
--
ALTER TABLE `training_plan`
  ADD PRIMARY KEY (`PLANID`),
  ADD KEY `FK_ORGANIZUJE` (`TRAINERID`),
  ADD KEY `FK_PRATIPLAN` (`CLIENTID`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`USERID`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `client`
--
ALTER TABLE `client`
  MODIFY `CLIENTID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=18;

--
-- AUTO_INCREMENT for table `progress`
--
ALTER TABLE `progress`
  MODIFY `PROGRESSID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `training`
--
ALTER TABLE `training`
  MODIFY `TRAININGID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `training_plan`
--
ALTER TABLE `training_plan`
  MODIFY `PLANID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `USERID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `progress`
--
ALTER TABLE `progress`
  ADD CONSTRAINT `FK_BELEZINAPREDAK` FOREIGN KEY (`CLIENTID`) REFERENCES `client` (`CLIENTID`);

--
-- Constraints for table `schedule`
--
ALTER TABLE `schedule`
  ADD CONSTRAINT `FK_ZAKAZAN2` FOREIGN KEY (`TRAININGID`) REFERENCES `training` (`TRAININGID`);

--
-- Constraints for table `training`
--
ALTER TABLE `training`
  ADD CONSTRAINT `FK_PRISUSTVUJE` FOREIGN KEY (`CLIENTID`) REFERENCES `client` (`CLIENTID`),
  ADD CONSTRAINT `FK_VODITRENING` FOREIGN KEY (`TRAINERID`) REFERENCES `trainer` (`TRAINERID`),
  ADD CONSTRAINT `FK_ZAKAZAN` FOREIGN KEY (`SCHEDULEID`) REFERENCES `schedule` (`SCHEDULEID`);

--
-- Constraints for table `training_plan`
--
ALTER TABLE `training_plan`
  ADD CONSTRAINT `FK_ORGANIZUJE` FOREIGN KEY (`TRAINERID`) REFERENCES `trainer` (`TRAINERID`),
  ADD CONSTRAINT `FK_PRATIPLAN` FOREIGN KEY (`CLIENTID`) REFERENCES `client` (`CLIENTID`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
