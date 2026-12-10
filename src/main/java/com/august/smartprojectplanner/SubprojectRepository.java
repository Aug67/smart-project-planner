package com.august.smartprojectplanner;

import java.util.*;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class SubprojectRepository {

    private final JdbcTemplate jdbcTemp;

    public SubprojectRepository(JdbcTemplate jdbcTemp){
        this.jdbcTemp = jdbcTemp;
    }


    public void save(String name, int projectId){

        String sql = "INSERT INTO subprojects (name, project_id) VALUES (?, ?)";

        jdbcTemp.update(sql, name, projectId);
    }

    public List<Subproject> findByProjectId(int projectId){

        String sql = "SELECT * FROM subprojects WHERE project_id = ?";

        return jdbcTemp.query(sql, (rs, rowNum) ->
                new Subproject(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("project_id")), projectId);

    }






}
