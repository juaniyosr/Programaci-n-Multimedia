SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS pmdm CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pmdm;

DROP TABLE IF EXISTS videojuegos;
CREATE TABLE videojuegos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    plataforma VARCHAR(100) NOT NULL,
    imagen VARCHAR(255) NOT NULL
);

INSERT INTO videojuegos (titulo, plataforma, imagen) VALUES
('Zelda: Breath of the Wild', 'Nintendo Switch', 'https://picsum.photos/id/1011/300/300'),
('Mario Kart 8', 'Nintendo Switch', 'https://picsum.photos/id/1015/300/300'),
('The Witcher 3', 'PC / PS4 / Xbox One', 'https://picsum.photos/id/1018/300/300'),
('God of War', 'PlayStation', 'https://picsum.photos/id/1020/300/300'),
('Hollow Knight', 'PC / Switch', 'https://picsum.photos/id/1024/300/300'),
('Celeste', 'PC / Switch', 'https://picsum.photos/id/1025/300/300'),
('Stardew Valley', 'PC / Móvil', 'https://picsum.photos/id/1035/300/300'),
('Minecraft', 'Multiplataforma', 'https://picsum.photos/id/1039/300/300');