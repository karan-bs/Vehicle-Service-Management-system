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
-- Table structure for table `service_booking`
--

DROP TABLE IF EXISTS `service_booking`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `service_booking` (
  `booking_id` int NOT NULL AUTO_INCREMENT,
  `customer_id` int NOT NULL,
  `vehicle_id` int NOT NULL,
  `package_id` int NOT NULL,
  `manager_id` int DEFAULT NULL,
  `mechanic_id` int DEFAULT NULL,
  `booking_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `service_date` date DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `notes` varchar(255) DEFAULT NULL,
  `center_id` int DEFAULT NULL,
  PRIMARY KEY (`booking_id`),
  KEY `fk_booking_customer` (`customer_id`),
  KEY `fk_booking_vehicle` (`vehicle_id`),
  KEY `fk_booking_package` (`package_id`),
  KEY `fk_booking_manager` (`manager_id`),
  KEY `fk_booking_mechanic` (`mechanic_id`),
  KEY `fk_booking_center` (`center_id`),
  CONSTRAINT `fk_booking_center` FOREIGN KEY (`center_id`) REFERENCES `service_center` (`center_id`),
  CONSTRAINT `fk_booking_customer` FOREIGN KEY (`customer_id`) REFERENCES `customer` (`customer_id`) ON DELETE CASCADE,
  CONSTRAINT `fk_booking_manager` FOREIGN KEY (`manager_id`) REFERENCES `manager` (`manager_id`),
  CONSTRAINT `fk_booking_mechanic` FOREIGN KEY (`mechanic_id`) REFERENCES `mechanic` (`mechanic_id`),
  CONSTRAINT `fk_booking_package` FOREIGN KEY (`package_id`) REFERENCES `service_package` (`package_id`),
  CONSTRAINT `fk_booking_vehicle` FOREIGN KEY (`vehicle_id`) REFERENCES `vehicle` (`vehicle_id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `service_booking`
--

LOCK TABLES `service_booking` WRITE;
/*!40000 ALTER TABLE `service_booking` DISABLE KEYS */;
INSERT INTO `service_booking` VALUES (1,1,1,1,NULL,1,'2026-09-23 06:07:51','2026-09-25','VEHICLE_RECEIVED','Please check brake pads too',1),(2,2,2,2,NULL,NULL,'2026-09-23 08:17:20','2026-09-02','VEHICLE_RECEIVED','N/A',1),(3,2,2,2,NULL,NULL,'2026-09-23 08:17:24','2026-09-02','VEHICLE_RECEIVED','N/A',1),(4,2,2,2,NULL,NULL,'2026-09-23 08:24:46','2026-09-02','VEHICLE_RECEIVED','No',1),(5,2,2,2,NULL,NULL,'2026-09-23 08:24:50','2026-09-02','COMPLETED','No',1),(6,2,2,3,NULL,NULL,'2026-09-23 08:39:57','2026-09-04','COMPLETED','nope',1),(7,2,2,3,NULL,1,'2026-09-23 08:39:59','2026-09-04','COMPLETED','nope',1),(8,3,6,3,NULL,3,'2026-09-26 14:01:13','2026-09-02','IN_PROGRESS','N/A',1),(9,4,7,2,NULL,NULL,'2026-09-30 07:06:55','2026-10-02','COMPLETED','Brakes loose',1),(10,2,8,3,NULL,2,'2026-10-05 11:28:06','2026-10-06','ASSIGNED','no',1),(11,2,2,2,NULL,NULL,'2026-10-07 11:22:35','2026-10-08','PENDING','None',1),(12,2,8,1,NULL,NULL,'2026-10-12 02:12:10','2026-10-12','PENDING','No',1);
/*!40000 ALTER TABLE `service_booking` ENABLE KEYS */;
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
