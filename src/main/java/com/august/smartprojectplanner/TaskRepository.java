package com.august.smartprojectplanner;

import java.util.*;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class TaskRepository {

    private final JdbcTemplate jdbcTemp;

    public TaskRepository(JdbcTemplate jdbcTemp){
        this.jdbcTemp = jdbcTemp;

    }


    public void save(String name, int subprojectId){

        String sql = "INSERT INTO tasks (name, subproject_id) VALUES (?, ?)";

        jdbcTemp.update(sql, name, subprojectId);
    }

    public List<Task> findBySubprojectId(int subprojectId){

        String sql = "SELECT * FROM tasks WHERE subproject_id = ?";

        return jdbcTemp.query(sql, (rs, rowNum) ->
                new Task(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("subproject_id")), subprojectId);
    }




}
