-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: vsms_db
-- ------------------------------------------------------
-- Server version	8.0.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `breakdown_request`
--

DROP TABLE IF EXISTS `breakdown_request`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `breakdown_request` (
  `request_id` int NOT NULL AUTO_INCREMENT,
  `customer_id` int NOT NULL,
  `vehicle_id` int NOT NULL,
  `manager_id` int DEFAULT NULL,
  `mechanic_id` int DEFAULT NULL,
  `location` varchar(255) NOT NULL,
  `issue_description` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `request_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `center_id` int DEFAULT NULL,
  PRIMARY KEY (`request_id`),
  KEY `fk_bd_customer` (`customer_id`),
  KEY `fk_bd_vehicle` (`vehicle_id`),
  KEY `fk_bd_manager` (`manager_id`),
  KEY `fk_breakdown_mechanic` (`mechanic_id`),
  KEY `fk_breakdown_center` (`center_id`),
  CONSTRAINT `fk_bd_customer` FOREIGN KEY (`customer_id`) REFERENCES `customer` (`customer_id`) ON DELETE CASCADE,
  CONSTRAINT `fk_bd_manager` FOREIGN KEY (`manager_id`) REFERENCES `manager` (`manager_id`),
  CONSTRAINT `fk_bd_vehicle` FOREIGN KEY (`vehicle_id`) REFERENCES `vehicle` (`vehicle_id`) ON DELETE CASCADE,
  CONSTRAINT `fk_breakdown_center` FOREIGN KEY (`center_id`) REFERENCES `service_center` (`center_id`),
  CONSTRAINT `fk_breakdown_mechanic` FOREIGN KEY (`mechanic_id`) REFERENCES `mechanic` (`mechanic_id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `breakdown_request`
--

LOCK TABLES `breakdown_request` WRITE;
/*!40000 ALTER TABLE `breakdown_request` DISABLE KEYS */;
INSERT INTO `breakdown_request` VALUES (1,1,1,1,NULL,'NH-48, near Vellore toll','Engine overheating, car stalled','RESOLVED','2026-09-23 06:29:35',1),(2,1,1,1,NULL,'NH-48, near Vellore toll','Engine overheating, car stalled','RESOLVED','2026-09-23 06:30:43',1),(3,2,2,1,NULL,'Nagercoil collectorate opposite road','Vehicle Turned off automatically, No starting again','RESOLVED','2026-09-23 08:31:15',1),(4,2,2,1,NULL,'Nagercoil collectorate opposite road','Vehicle Turned off automatically, No starting again','RESOLVED','2026-09-23 08:31:17',1),(5,2,2,1,NULL,'India','Tyre puncture','RESOLVED','2026-09-23 09:05:58',1),(6,2,2,1,NULL,'India','Tyre puncture','RESOLVED','2026-09-23 09:06:11',1),(7,2,2,2,NULL,'Trivandrum','Nothing','RESOLVED','2026-09-23 09:12:37',1),(8,2,2,1,NULL,'Trivandrum','Nothing','ASSIGNED','2026-09-23 09:12:38',1),(9,2,2,2,NULL,'Trivandrum','Nothing','RESOLVED','2026-09-23 09:12:44',1),(10,2,2,NULL,2,'Trivandrum','Nothing','RESOLVED','2026-09-23 09:12:47',1),(11,3,6,1,NULL,'TVM Central','Unable to Start','ASSIGNED','2026-09-26 14:02:26',1),(12,4,7,NULL,NULL,'TVM Central','Unable to start the vehicle','PENDING','2026-09-30 07:07:36',1),(13,2,8,NULL,1,'Trivandrum','Unable to start.....','RESOLVED','2026-10-07 11:26:25',1),(14,2,4,NULL,NULL,'Nemom','Starting problem','PENDING','2026-10-12 02:12:55',1);
/*!40000 ALTER TABLE `breakdown_request` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-01 22:00:55
