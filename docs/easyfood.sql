mysqldump: [Warning] Using a password on the command line interface can be insecure.
-- MySQL dump 10.13  Distrib 9.4.0, for macos15 (x86_64)
--
-- Host: localhost    Database: easyfood
-- ------------------------------------------------------
-- Server version	9.4.0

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
-- Current Database: `easyfood`
--

/*!40000 DROP DATABASE IF EXISTS `easyfood`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `easyfood` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `easyfood`;

--
-- Table structure for table `carrito`
--

DROP TABLE IF EXISTS `carrito`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `carrito` (
  `id_carrito` int NOT NULL AUTO_INCREMENT,
  `fecha_creacion` datetime NOT NULL,
  `total` decimal(10,2) DEFAULT NULL,
  `id_usuario` int NOT NULL,
  PRIMARY KEY (`id_carrito`),
  KEY `fk_carrito_usuario` (`id_usuario`),
  CONSTRAINT `fk_carrito_usuario` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `carrito`
--

LOCK TABLES `carrito` WRITE;
/*!40000 ALTER TABLE `carrito` DISABLE KEYS */;
INSERT INTO `carrito` VALUES (1,'2026-05-28 14:07:38',50000.00,1),(2,'2026-05-28 14:07:38',28000.00,4);
/*!40000 ALTER TABLE `carrito` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `carrito_item`
--

DROP TABLE IF EXISTS `carrito_item`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `carrito_item` (
  `id_carrito_item` int NOT NULL AUTO_INCREMENT,
  `cantidad` int NOT NULL,
  `precio` decimal(10,2) DEFAULT NULL,
  `id_carrito` int NOT NULL,
  `id_producto` int NOT NULL,
  PRIMARY KEY (`id_carrito_item`),
  KEY `fk_carritoitem_carrito` (`id_carrito`),
  KEY `fk_carritoitem_producto` (`id_producto`),
  CONSTRAINT `fk_carritoitem_carrito` FOREIGN KEY (`id_carrito`) REFERENCES `carrito` (`id_carrito`),
  CONSTRAINT `fk_carritoitem_producto` FOREIGN KEY (`id_producto`) REFERENCES `producto` (`id_producto`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `carrito_item`
--

LOCK TABLES `carrito_item` WRITE;
/*!40000 ALTER TABLE `carrito_item` DISABLE KEYS */;
INSERT INTO `carrito_item` VALUES (1,2,25000.00,1,1),(2,1,28000.00,2,12);
/*!40000 ALTER TABLE `carrito_item` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orden`
--

DROP TABLE IF EXISTS `orden`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orden` (
  `id_orden` int NOT NULL AUTO_INCREMENT,
  `fecha` datetime NOT NULL,
  `estado` varchar(20) NOT NULL DEFAULT 'PENDIENTE',
  `total` decimal(10,2) DEFAULT NULL,
  `id_usuario` int NOT NULL,
  PRIMARY KEY (`id_orden`),
  KEY `fk_orden_usuario` (`id_usuario`),
  CONSTRAINT `fk_orden_usuario` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orden`
--

LOCK TABLES `orden` WRITE;
/*!40000 ALTER TABLE `orden` DISABLE KEYS */;
INSERT INTO `orden` VALUES (1,'2026-05-28 14:03:46','PENDIENTE',33000.00,1),(2,'2026-05-28 14:03:46','ENTREGADO',35000.00,1),(3,'2026-05-28 14:07:38','CONFIRMADO',47000.00,4),(4,'2026-05-28 14:07:38','PREPARANDO',28000.00,5),(5,'2026-05-28 14:07:38','ENVIANDO',38000.00,1),(6,'2026-05-28 14:07:38','PENDIENTE',22000.00,4),(7,'2026-05-28 14:07:38','CANCELADO',12000.00,5);
/*!40000 ALTER TABLE `orden` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orden_item`
--

DROP TABLE IF EXISTS `orden_item`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orden_item` (
  `id_orden_item` int NOT NULL AUTO_INCREMENT,
  `cantidad` int NOT NULL,
  `precio` decimal(10,2) DEFAULT NULL,
  `subtotal` decimal(10,2) DEFAULT NULL,
  `id_orden` int NOT NULL,
  `id_producto` int NOT NULL,
  PRIMARY KEY (`id_orden_item`),
  KEY `fk_ordenitem_orden` (`id_orden`),
  KEY `fk_ordenitem_producto` (`id_producto`),
  CONSTRAINT `fk_ordenitem_orden` FOREIGN KEY (`id_orden`) REFERENCES `orden` (`id_orden`),
  CONSTRAINT `fk_ordenitem_producto` FOREIGN KEY (`id_producto`) REFERENCES `producto` (`id_producto`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orden_item`
--

LOCK TABLES `orden_item` WRITE;
/*!40000 ALTER TABLE `orden_item` DISABLE KEYS */;
INSERT INTO `orden_item` VALUES (1,1,25000.00,25000.00,1,1),(2,1,8000.00,8000.00,1,2),(3,1,35000.00,35000.00,2,3),(4,1,35000.00,35000.00,3,6),(5,1,12000.00,12000.00,3,14),(6,1,28000.00,28000.00,4,12),(7,1,38000.00,38000.00,5,7),(8,1,22000.00,22000.00,6,9),(9,1,12000.00,12000.00,7,14);
/*!40000 ALTER TABLE `orden_item` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `producto`
--

DROP TABLE IF EXISTS `producto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `producto` (
  `id_producto` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(150) NOT NULL,
  `descripcion` varchar(500) DEFAULT NULL,
  `precio` decimal(10,2) DEFAULT NULL,
  `imagen_url` varchar(500) DEFAULT NULL,
  `disponible` tinyint(1) DEFAULT '1',
  `id_restaurante` int NOT NULL,
  PRIMARY KEY (`id_producto`),
  KEY `fk_producto_restaurante` (`id_restaurante`),
  CONSTRAINT `fk_producto_restaurante` FOREIGN KEY (`id_restaurante`) REFERENCES `restaurante` (`id_restaurante`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `producto`
--

LOCK TABLES `producto` WRITE;
/*!40000 ALTER TABLE `producto` DISABLE KEYS */;
INSERT INTO `producto` VALUES (1,'Whopper','Hamburguesa grande con tomate',25000.00,'whopper.jpg',1,1),(2,'Papas Fritas','Porcion grande',8000.00,'papas.jpg',1,1),(3,'Pizza Hawaiana','Pizza con piÃ±a y jamÃ³n',35000.00,'hawaiana.jpg',1,2),(4,'Pizza Pepperoni','Pizza clÃ¡sica',32000.00,'pepperoni.jpg',1,2),(5,'Crepe Nutella','Crepe con nutella y fresas',18000.00,'crepe.jpg',1,3),(6,'Combo Whopper','Whopper + papas + bebida',35000.00,'combo.jpg',1,1),(7,'Pizza Mexicana','Pizza con jalapeÃ±os',38000.00,'mexicana.jpg',1,2),(8,'Crepe Frutas','Crepe con frutas tropicales',16000.00,'crepefr.jpg',1,3),(9,'Tacos al Pastor','3 tacos al pastor',22000.00,'tacos.jpg',1,4),(10,'Burrito Grande','Burrito de carne',24000.00,'burrito.jpg',1,4),(11,'Combo Sushi','12 piezas variadas',45000.00,'sushi.jpg',1,5),(12,'Roll California','8 piezas',28000.00,'california.jpg',1,5),(13,'Pollo 8 Piezas','Balde con 8 piezas',42000.00,'pollo.jpg',1,6),(14,'Helado Vainilla','Vaso doble bola',12000.00,'vainilla.jpg',1,7),(15,'Banana Split','Postre clÃ¡sico',18000.00,'split.jpg',1,7);
/*!40000 ALTER TABLE `producto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `restaurante`
--

DROP TABLE IF EXISTS `restaurante`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `restaurante` (
  `id_restaurante` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(150) NOT NULL,
  `categoria` varchar(100) NOT NULL,
  `descripcion` varchar(500) DEFAULT NULL,
  `calificacion` decimal(2,1) DEFAULT NULL,
  PRIMARY KEY (`id_restaurante`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `restaurante`
--

LOCK TABLES `restaurante` WRITE;
/*!40000 ALTER TABLE `restaurante` DISABLE KEYS */;
INSERT INTO `restaurante` VALUES (1,'Burger King','Hamburguesas','Hamburguesas a la parrilla',4.5),(2,'Pizza Hut','Pizza','Pizzas artesanales',4.2),(3,'Crepes y Waffles','Postres','Postres y crepes deliciosos',4.8),(4,'Tacos El PatrÃ³n','Mexicana','Tacos autÃ©nticos mexicanos',4.6),(5,'Sushi Express','Japonesa','Sushi fresco al instante',4.7),(6,'Pollo Frito Express','Pollo','Pollo frito crujiente',4.3),(7,'Helados Mimos','Postres','Helados artesanales',4.9);
/*!40000 ALTER TABLE `restaurante` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `contrasena` varchar(255) NOT NULL,
  `rol` varchar(20) NOT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'Laura Gomez','laura@mail.com','123456','USUARIO'),(2,'Carlos Ruiz','carlos@mail.com','admin123','ADMIN'),(4,'Sofia Martinez','sofia@mail.com','matias123','USUARIO'),(5,'Juan Restrepo','juan@mail.com','george123','USUARIO'),(6,'Pizza Hut Manager','pizzamanager@mail.com','pizza123','RESTAURANTE');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-28 20:27:17
