CREATE DATABASE IF NOT EXISTS smart_project_planner;
USE smart_project_planner;
CREATE TABLE IF NOT EXISTS projects (

    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(999) NOT NULL

 );


CREATE TABLE IF NOT EXISTS subprojects (

    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(999) NOT NULL,
    project_id INT NOT NULL,
    FOREIGN KEY (project_id) REFERENCES projects(id)

);