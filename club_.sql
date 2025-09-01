CREATE TABLE `jdbc_club` (
  `club_id` varchar(50) NOT NULL,
  `club_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `club_created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`club_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


CREATE TABLE `jdbc_club_registrations` (
  `student_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '학생_아이디',
  `club_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'club_아이디',
  KEY `club_registrations_pk` (`student_id`,`club_id`),
  KEY `fk_club_id` (`club_id`),
  CONSTRAINT `fk_club_id` FOREIGN KEY (`club_id`) REFERENCES `jdbc_club` (`club_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_student_id` FOREIGN KEY (`student_id`) REFERENCES `jdbc_students` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;