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


CREATE TABLE IF NOT EXISTS tasks (

    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(999) NOT NULL,
    subproject_id INT NOT NULL,
    FOREIGN KEY (subproject_id) REFERENCES subprojects(id)

);


CREATE TABLE IF NOT EXISTS subtasks (

    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(999) NOT NULL,
    task_id INT NOT NULL,
    FOREIGN KEY (task_id) REFERENCES tasks(id)

);
