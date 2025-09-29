-- MySQL dump 10.13  Distrib 8.0.34, for Win64 (x86_64)
--
-- Host: localhost    Database: magazine_db
-- ------------------------------------------------------
-- Server version	8.0.34

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `alocare_angajat`
--

DROP TABLE IF EXISTS `alocare_angajat`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `alocare_angajat` (
  `id_alocare` int NOT NULL AUTO_INCREMENT,
  `id_utilizator` int NOT NULL,
  `id_magazin` int NOT NULL,
  PRIMARY KEY (`id_alocare`),
  UNIQUE KEY `unique_utilizator_magazin` (`id_utilizator`),
  KEY `id_magazin` (`id_magazin`),
  CONSTRAINT `alocare_angajat_ibfk_1` FOREIGN KEY (`id_magazin`) REFERENCES `magazin` (`id_magazin`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `alocare_angajat`
--

LOCK TABLES `alocare_angajat` WRITE;
/*!40000 ALTER TABLE `alocare_angajat` DISABLE KEYS */;
INSERT INTO `alocare_angajat` VALUES (1,4,1),(3,2,3),(4,10,1),(5,11,3),(6,12,3);
/*!40000 ALTER TABLE `alocare_angajat` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `magazin`
--

DROP TABLE IF EXISTS `magazin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `magazin` (
  `id_magazin` int NOT NULL AUTO_INCREMENT,
  `nume` varchar(100) NOT NULL,
  `adresa` varchar(255) DEFAULT NULL,
  `oras` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id_magazin`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `magazin`
--

LOCK TABLES `magazin` WRITE;
/*!40000 ALTER TABLE `magazin` DISABLE KEYS */;
INSERT INTO `magazin` VALUES (1,'Magazin Universitate','Str. Academiei 10','Bucuresti'),(2,'Magazin Mall Vitan','Calea Vitan 55-59','Bucuresti'),(3,'Magazin Iulius Mall','Str. Alexandru Vaida Voevod 53B','Cluj-Napoca'),(4,'Magazin City Park','Bulevardul Alexandru Lapusneanu 116C','Constanta');
/*!40000 ALTER TABLE `magazin` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-07-08 21:06:41
