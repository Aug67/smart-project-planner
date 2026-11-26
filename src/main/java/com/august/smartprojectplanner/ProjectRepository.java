package com.august.smartprojectplanner;

import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.*;




@Repository
public class ProjectRepository {

    private final JdbcTemplate jdbcTemp;


    public ProjectRepository(JdbcTemplate jdbcTemp){
        this.jdbcTemp = jdbcTemp;
    }


    public void save(String name){
        String sql = "INSERT INTO projects (name) VALUES (?)";
        jdbcTemp.update(sql, name);
    }

    public List<Project> findAll(){
        String sql = "SELECT * FROM projects";

        return jdbcTemp.query(sql, (rs, rowNum) ->
                new Project(rs.getInt("id"), rs.getString("name")));



    }


}
