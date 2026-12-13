package com.august.smartprojectplanner;

import java.util.*;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class SubtaskRepository {

    private final JdbcTemplate jdbcTemp;

    public SubtaskRepository(JdbcTemplate jdbcTemp){
        this.jdbcTemp = jdbcTemp;
    }

    public void save(String name, int taskId){

        String sql = "INSERT INTO subtasks (name, task_id) VALUES (?, ?)";

        jdbcTemp.update(sql, name, taskId);
    }


    public List<Subtask> findByTaskId(int taskId){

        String sql = "SELECT * FROM subtasks WHERE task_id = ?";

        return jdbcTemp.query(sql, (rs, rowNum) ->
                new Subtask(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("task_id")), taskId);
    }





}
