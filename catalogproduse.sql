-- MySQL dump 10.13  Distrib 8.0.34, for Win64 (x86_64)
--
-- Host: localhost    Database: catalogproduse_db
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
-- Table structure for table `produs_imagini`
--

DROP TABLE IF EXISTS `produs_imagini`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `produs_imagini` (
  `id` int NOT NULL AUTO_INCREMENT,
  `id_produs` int DEFAULT NULL,
  `imagine_url` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `produs_imagini_ibfk_1` (`id_produs`),
  CONSTRAINT `produs_imagini_ibfk_1` FOREIGN KEY (`id_produs`) REFERENCES `produse` (`id_produs`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=97 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `produs_imagini`
--

LOCK TABLES `produs_imagini` WRITE;
/*!40000 ALTER TABLE `produs_imagini` DISABLE KEYS */;
INSERT INTO `produs_imagini` VALUES (11,11,'images/crema_clinique.jpg'),(14,14,'images/ruj_chanel.jpeg'),(39,13,'images/clinique_foundation.jpeg'),(57,15,'images/dior_red.webp'),(58,15,'images/ruj_dior.jpeg'),(60,20,'images/lapte_demachiant_bioderma.png'),(63,5,'images/creion_rimmel.avif'),(65,6,'images/gel_dus_dove.webp'),(69,2,'images/crema_nivea.png'),(70,2,'images/crema_nivea_2.png'),(71,7,'images/masca_sephora.avif'),(72,7,'images/masca_sephora_2.avif'),(73,7,'images/masca_sephora_3.jpg'),(76,8,'images/estee_lauder_crema.jpg'),(77,8,'images/crema_estee_2.jpg'),(78,8,'images/crema_estee_3.jpg'),(79,9,'images/balsam_buze_nivea.png'),(80,9,'images/balsam_nivea_2.webp'),(81,12,'images/anti_aging_clinique.jpg'),(82,12,'images/ser_clinique_2.avif'),(85,4,'images/ruj_rosu_maybellin.jpg'),(86,4,'images/ruj_maybelline.jpg'),(87,4,'images/ruj_maybelline_3.avif'),(88,3,'images/sampon_head.jpg'),(89,3,'images/head2.webp'),(90,1,'images/crema-hidratanta-nivea.png'),(91,1,'images/crema_nivea_3.webp'),(92,1,'images/nivea3.avif');
/*!40000 ALTER TABLE `produs_imagini` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `produse`
--

DROP TABLE IF EXISTS `produse`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `produse` (
  `id_produs` int NOT NULL AUTO_INCREMENT,
  `denumire` varchar(100) NOT NULL,
  `descriere` text,
  `pret_achizitie` double NOT NULL,
  `pret_vanzare` double NOT NULL,
  `producator_nume` varchar(100) DEFAULT NULL,
  `tara_origine` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id_produs`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `produse`
--

LOCK TABLES `produse` WRITE;
/*!40000 ALTER TABLE `produse` DISABLE KEYS */;
INSERT INTO `produse` VALUES (1,'Crema hidratanta','Crema pentru ten uscat',15,30,'Nivea','Germania'),(2,'Crema de fata','Crema hidratanta de zi',15,25.5,'Nivea','Germania'),(3,'Sampon revitalizant','Sampon pentru par deteriorat',12,25,'Head & Shoulders','SUA'),(4,'Ruj rosu','Ruj mat rezistent la transfer',18,35,'Maybelline','SUA'),(5,'Creion dermatograf','Contur precis',10,25,'Rimmel','UK'),(6,'Gel de dus','Arome de trandafir',9,16.9,'Dove','UK'),(7,'Masca de fata','Purifianta',11,20,'Sephora','Franta'),(8,'Crema de fata','Crema hidratanta intensiv 24h',24,46.9,'Estee Lauder','SUA'),(9,'Balsam Buze ExtraCare','Balsam hidratant pentru buze',22,39.99,'Nivea','Germania'),(11,'Crema de fata','Hidratare zilnică intensă',60,120,'Clinique','SUA'),(12,'Ser anti-aging','Reduce ridurile și liniile fine',90,185,'Clinique','SUA'),(13,'Fond de ten','Acoperire naturală și uniformă',0,149.9,'Clinique','SUA'),(14,'Ruj roșu','Ruj de buze roșu intens cu finish mat',95,180,'Chanel','Franta'),(15,'Ruj roșu','Ruj cremos de culoare roșu aprins',0,165,'Dior','Franta'),(20,'Demachiant Natural','',20,44.5,'Bioderma','Spania');
/*!40000 ALTER TABLE `produse` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-07-08 21:01:59
