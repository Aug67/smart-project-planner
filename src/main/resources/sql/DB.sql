CREATE DATABASE IF NOT EXISTS smart_project_planner;
USE smart_project_planner;
CREATE TABLE IF NOT EXISTS projects (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        name VARCHAR(999) NOT NULL
    );
