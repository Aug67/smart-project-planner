USE smart_project_planner;

INSERT INTO projects (name)
VALUES ('Udvikling af hjemmeside');


INSERT INTO subprojects (name, project_id)
VALUES ('Frontend', LAST_INSERT_ID());


INSERT INTO tasks (name, subproject_id)
Values ('Forside', LAST_INSERT_ID());

INSERT INTO subtasks (name, task_id)
VALUES ('Menu på forside', LAST_INSERT_ID());






